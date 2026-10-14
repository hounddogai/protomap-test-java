package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict renewal schedules through their life cycle and keeps a journal of what it did. */
public record StrictRenewalScheduleService(
        StrictRenewalScheduleStore store,
        StrictRenewalScheduleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        StrictRenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict renewal schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictRenewalScheduleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        StrictRenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict renewal schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictRenewalScheduleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (StrictRenewalSchedule item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
