package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return forecasts through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnForecastDesk(
        StatutoryReturnForecastStore store,
        StatutoryReturnForecastValidator validator,
        Clock clock,
        List<String> journal,
        StatutoryReturnForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        StatutoryReturnForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnForecastStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        StatutoryReturnForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnForecastStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        StatutoryReturnForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return forecast %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (StatutoryReturnForecast item : store.list()) {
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
