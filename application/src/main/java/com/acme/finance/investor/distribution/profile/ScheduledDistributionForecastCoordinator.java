package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled distribution forecasts through their life cycle and keeps a journal of what it did. */
public record ScheduledDistributionForecastCoordinator(
        ScheduledDistributionForecastStore store,
        ScheduledDistributionForecastValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledDistributionForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ScheduledDistributionForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled distribution forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledDistributionForecastStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        ScheduledDistributionForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled distribution forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledDistributionForecastStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        ScheduledDistributionForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled distribution forecast %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledDistributionForecast item : store.list()) {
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
