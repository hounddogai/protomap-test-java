package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close forecasts through their life cycle and keeps a journal of what it did. */
public record PeriodCloseForecastService(
        PeriodCloseForecastStore store,
        PeriodCloseForecastValidator validator,
        Clock clock,
        List<String> journal,
        PeriodCloseForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PeriodCloseForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseForecastStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        PeriodCloseForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseForecastStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        PeriodCloseForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close forecast %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PeriodCloseForecast item : store.list()) {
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
