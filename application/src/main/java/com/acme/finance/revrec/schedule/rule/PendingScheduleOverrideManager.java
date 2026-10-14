package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending schedule overrides through their life cycle and keeps a journal of what it did. */
public record PendingScheduleOverrideManager(
        PendingScheduleOverrideStore store,
        PendingScheduleOverrideValidator validator,
        Clock clock,
        List<String> journal,
        PendingScheduleOverrideEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PendingScheduleOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending schedule override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingScheduleOverrideStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        PendingScheduleOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending schedule override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingScheduleOverrideStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        PendingScheduleOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending schedule override %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingScheduleOverride item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
