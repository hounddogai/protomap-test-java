package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves driver schedules through their life cycle and keeps a journal of what it did. */
public record DriverScheduleDesk(
        DriverScheduleStore store,
        DriverScheduleValidator validator,
        Clock clock,
        List<String> journal,
        DriverScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        DriverSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DriverScheduleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        DriverSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DriverScheduleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        DriverSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver schedule %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (DriverSchedule item : store.list()) {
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
