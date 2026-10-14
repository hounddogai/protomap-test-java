package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling sweep forecasts through their life cycle and keeps a journal of what it did. */
public record RollingSweepForecastCoordinator(
        RollingSweepForecastStore store,
        RollingSweepForecastValidator validator,
        Clock clock,
        List<String> journal,
        RollingSweepForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RollingSweepForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling sweep forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingSweepForecastStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        RollingSweepForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling sweep forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingSweepForecastStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        RollingSweepForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling sweep forecast %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingSweepForecast item : store.list()) {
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
