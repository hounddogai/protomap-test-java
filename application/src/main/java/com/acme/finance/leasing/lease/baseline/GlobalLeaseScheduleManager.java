package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global lease schedules through their life cycle and keeps a journal of what it did. */
public record GlobalLeaseScheduleManager(
        GlobalLeaseScheduleStore store,
        GlobalLeaseScheduleValidator validator,
        Clock clock,
        List<String> journal,
        GlobalLeaseScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        GlobalLeaseSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global lease schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalLeaseScheduleStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        GlobalLeaseSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global lease schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalLeaseScheduleStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        GlobalLeaseSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global lease schedule %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalLeaseSchedule item : store.list()) {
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
