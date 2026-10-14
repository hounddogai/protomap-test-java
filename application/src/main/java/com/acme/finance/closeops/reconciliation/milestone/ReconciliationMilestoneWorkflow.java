package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves reconciliation milestones through their life cycle and keeps a journal of what it did. */
public record ReconciliationMilestoneWorkflow(
        ReconciliationMilestoneStore store,
        ReconciliationMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        ReconciliationMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ReconciliationMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ReconciliationMilestoneStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        ReconciliationMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ReconciliationMilestoneStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        ReconciliationMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation milestone %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ReconciliationMilestone item : store.list()) {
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
