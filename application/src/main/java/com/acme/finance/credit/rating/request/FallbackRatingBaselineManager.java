package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback rating baselines through their life cycle and keeps a journal of what it did. */
public record FallbackRatingBaselineManager(
        FallbackRatingBaselineStore store,
        FallbackRatingBaselineValidator validator,
        Clock clock,
        List<String> journal,
        FallbackRatingBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        FallbackRatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback rating baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackRatingBaselineStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        FallbackRatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback rating baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackRatingBaselineStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackRatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback rating baseline %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackRatingBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
