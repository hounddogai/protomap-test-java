package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual renewal schedules through their life cycle and keeps a journal of what it did. */
public record ManualRenewalScheduleDesk(
        ManualRenewalScheduleStore store,
        ManualRenewalScheduleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ManualRenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual renewal schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualRenewalScheduleStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        ManualRenewalSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual renewal schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualRenewalScheduleStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ManualRenewalSchedule item : store.list()) {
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
