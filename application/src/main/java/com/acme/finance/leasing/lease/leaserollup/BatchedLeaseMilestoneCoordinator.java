package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched lease milestones through their life cycle and keeps a journal of what it did. */
public record BatchedLeaseMilestoneCoordinator(
        BatchedLeaseMilestoneStore store,
        BatchedLeaseMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        BatchedLeaseMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedLeaseMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched lease milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedLeaseMilestoneStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        BatchedLeaseMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched lease milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedLeaseMilestoneStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        BatchedLeaseMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched lease milestone %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (BatchedLeaseMilestone item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
                continue;
            }
            List<String> problems = validator.validate(item);
            if (problems.isEmpty()) {
                continue;
            }
            note(String.format("%s needs attention: %s", item.getCode(), String.join(", ", problems)));
            changed++;
        }
        return changed;
    }
}
