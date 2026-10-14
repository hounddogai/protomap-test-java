package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive validation schedules through their life cycle and keeps a journal of what it did. */
public record AdaptiveValidationScheduleManager(
        AdaptiveValidationScheduleStore store,
        AdaptiveValidationScheduleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AdaptiveValidationSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive validation schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveValidationScheduleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        AdaptiveValidationSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive validation schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveValidationScheduleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (AdaptiveValidationSchedule item : store.list()) {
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
