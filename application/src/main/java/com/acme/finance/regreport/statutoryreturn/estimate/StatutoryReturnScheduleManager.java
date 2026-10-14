package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return schedules through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnScheduleManager(
        StatutoryReturnScheduleStore store,
        StatutoryReturnScheduleValidator validator,
        Clock clock,
        List<String> journal,
        StatutoryReturnScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        StatutoryReturnSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnScheduleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        StatutoryReturnSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnScheduleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        StatutoryReturnSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return schedule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (StatutoryReturnSchedule item : store.list()) {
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
