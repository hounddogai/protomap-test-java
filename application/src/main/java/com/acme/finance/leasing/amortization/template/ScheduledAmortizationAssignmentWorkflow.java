package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled amortization assignments through their life cycle and keeps a journal of what it did. */
public record ScheduledAmortizationAssignmentWorkflow(
        ScheduledAmortizationAssignmentStore store,
        ScheduledAmortizationAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledAmortizationAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ScheduledAmortizationAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled amortization assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledAmortizationAssignmentStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        ScheduledAmortizationAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled amortization assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledAmortizationAssignmentStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        ScheduledAmortizationAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled amortization assignment %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduledAmortizationAssignment item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
