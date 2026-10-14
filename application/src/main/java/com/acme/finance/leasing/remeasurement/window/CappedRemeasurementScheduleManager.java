package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped remeasurement schedules through their life cycle and keeps a journal of what it did. */
public record CappedRemeasurementScheduleManager(
        CappedRemeasurementScheduleStore store,
        CappedRemeasurementScheduleValidator validator,
        Clock clock,
        List<String> journal,
        CappedRemeasurementScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        CappedRemeasurementSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped remeasurement schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedRemeasurementScheduleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        CappedRemeasurementSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped remeasurement schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedRemeasurementScheduleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        CappedRemeasurementSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped remeasurement schedule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (CappedRemeasurementSchedule item : store.list()) {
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
