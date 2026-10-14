package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient template schedules through their life cycle and keeps a journal of what it did. */
public record LenientTemplateScheduleService(
        LenientTemplateScheduleStore store,
        LenientTemplateScheduleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LenientTemplateSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient template schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientTemplateScheduleStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        LenientTemplateSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient template schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientTemplateScheduleStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LenientTemplateSchedule item : store.list()) {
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
