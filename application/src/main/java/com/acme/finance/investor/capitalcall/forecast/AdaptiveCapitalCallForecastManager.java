package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive capital call forecasts through their life cycle and keeps a journal of what it did. */
public record AdaptiveCapitalCallForecastManager(
        AdaptiveCapitalCallForecastStore store,
        AdaptiveCapitalCallForecastValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveCapitalCallForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AdaptiveCapitalCallForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive capital call forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveCapitalCallForecastStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        AdaptiveCapitalCallForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive capital call forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveCapitalCallForecastStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        AdaptiveCapitalCallForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive capital call forecast %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptiveCapitalCallForecast item : store.list()) {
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
