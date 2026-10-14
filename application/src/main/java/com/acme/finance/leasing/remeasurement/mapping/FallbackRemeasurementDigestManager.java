package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback remeasurement digests through their life cycle and keeps a journal of what it did. */
public record FallbackRemeasurementDigestManager(
        FallbackRemeasurementDigestStore store,
        FallbackRemeasurementDigestValidator validator,
        Clock clock,
        List<String> journal,
        FallbackRemeasurementDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        FallbackRemeasurementDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback remeasurement digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackRemeasurementDigestStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        FallbackRemeasurementDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback remeasurement digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackRemeasurementDigestStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        FallbackRemeasurementDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback remeasurement digest %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackRemeasurementDigest item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
