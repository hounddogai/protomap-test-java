package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered credit line assignments through their life cycle and keeps a journal of what it did. */
public record TieredCreditLineAssignmentWorkflow(
        TieredCreditLineAssignmentStore store,
        TieredCreditLineAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        TieredCreditLineAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TieredCreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered credit line assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredCreditLineAssignmentStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        TieredCreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered credit line assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredCreditLineAssignmentStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        TieredCreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered credit line assignment %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TieredCreditLineAssignment item : store.list()) {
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
