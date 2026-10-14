package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling statutory return thresholds through their life cycle and keeps a journal of what it did. */
public record RollingStatutoryReturnThresholdDesk(
        RollingStatutoryReturnThresholdStore store,
        RollingStatutoryReturnThresholdValidator validator,
        Clock clock,
        List<String> journal,
        RollingStatutoryReturnThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RollingStatutoryReturnThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingStatutoryReturnThresholdStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        RollingStatutoryReturnThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingStatutoryReturnThresholdStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        RollingStatutoryReturnThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return threshold %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RollingStatutoryReturnThreshold item : store.list()) {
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
