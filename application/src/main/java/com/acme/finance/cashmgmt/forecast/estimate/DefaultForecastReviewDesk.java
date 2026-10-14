package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default forecast reviews through their life cycle and keeps a journal of what it did. */
public record DefaultForecastReviewDesk(
        DefaultForecastReviewStore store,
        DefaultForecastReviewValidator validator,
        Clock clock,
        List<String> journal,
        DefaultForecastReviewEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultForecastReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultForecastReviewStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        DefaultForecastReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultForecastReviewStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        DefaultForecastReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast review %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (DefaultForecastReview item : store.list()) {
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
