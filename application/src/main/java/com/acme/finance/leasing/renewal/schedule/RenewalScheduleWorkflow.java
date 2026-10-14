package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves renewal schedules through their life cycle and keeps a journal of what it did. */
public record RenewalScheduleWorkflow(
        RenewalScheduleStore store,
        RenewalScheduleValidator validator,
        Clock clock,
        List<String> journal,
        RenewalScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RenewalScheduleStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        RenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RenewalScheduleStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        RenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal schedule %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RenewalSchedule item : store.list()) {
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
