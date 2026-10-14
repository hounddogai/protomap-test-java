package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched period close claims through their life cycle and keeps a journal of what it did. */
public record BatchedPeriodCloseClaimCoordinator(
        BatchedPeriodCloseClaimStore store,
        BatchedPeriodCloseClaimValidator validator,
        Clock clock,
        List<String> journal,
        BatchedPeriodCloseClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        BatchedPeriodCloseClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched period close claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPeriodCloseClaimStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        BatchedPeriodCloseClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched period close claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPeriodCloseClaimStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        BatchedPeriodCloseClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched period close claim %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedPeriodCloseClaim item : store.list()) {
            if (item.isTerminal()) {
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
