package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default forecast tiers through their life cycle and keeps a journal of what it did. */
public record DefaultForecastTierManager(
        DefaultForecastTierStore store,
        DefaultForecastTierValidator validator,
        Clock clock,
        List<String> journal,
        DefaultForecastTierEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultForecastTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultForecastTierStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        DefaultForecastTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultForecastTierStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultForecastTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default forecast tier %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultForecastTier item : store.list()) {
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
