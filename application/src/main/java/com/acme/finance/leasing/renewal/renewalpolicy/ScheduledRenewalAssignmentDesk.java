package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled renewal assignments through their life cycle and keeps a journal of what it did. */
public record ScheduledRenewalAssignmentDesk(
        ScheduledRenewalAssignmentStore store,
        ScheduledRenewalAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledRenewalAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledRenewalAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled renewal assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledRenewalAssignmentStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        ScheduledRenewalAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled renewal assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledRenewalAssignmentStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        ScheduledRenewalAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled renewal assignment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledRenewalAssignment item : store.list()) {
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
