package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary variance thresholds through their life cycle and keeps a journal of what it did. */
public record PrimaryVarianceThresholdCoordinator(
        PrimaryVarianceThresholdStore store,
        PrimaryVarianceThresholdValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryVarianceThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryVarianceThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary variance threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryVarianceThresholdStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        PrimaryVarianceThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary variance threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryVarianceThresholdStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryVarianceThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary variance threshold %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PrimaryVarianceThreshold item : store.list()) {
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
