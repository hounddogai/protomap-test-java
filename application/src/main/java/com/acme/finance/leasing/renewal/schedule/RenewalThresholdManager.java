package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves renewal thresholds through their life cycle and keeps a journal of what it did. */
public record RenewalThresholdManager(
        RenewalThresholdStore store,
        RenewalThresholdValidator validator,
        Clock clock,
        List<String> journal,
        RenewalThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RenewalThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RenewalThresholdStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        RenewalThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RenewalThresholdStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        RenewalThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal threshold %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RenewalThreshold item : store.list()) {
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
