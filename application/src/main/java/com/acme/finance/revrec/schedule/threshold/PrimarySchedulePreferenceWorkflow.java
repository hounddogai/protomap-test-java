package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary schedule preferences through their life cycle and keeps a journal of what it did. */
public record PrimarySchedulePreferenceWorkflow(
        PrimarySchedulePreferenceStore store,
        PrimarySchedulePreferenceValidator validator,
        Clock clock,
        List<String> journal,
        PrimarySchedulePreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PrimarySchedulePreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary schedule preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimarySchedulePreferenceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        PrimarySchedulePreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary schedule preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimarySchedulePreferenceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        PrimarySchedulePreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary schedule preference %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PrimarySchedulePreference item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
