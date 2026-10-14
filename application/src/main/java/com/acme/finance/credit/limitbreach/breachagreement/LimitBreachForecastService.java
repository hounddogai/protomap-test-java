package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves limit breach forecasts through their life cycle and keeps a journal of what it did. */
public record LimitBreachForecastService(
        LimitBreachForecastStore store,
        LimitBreachForecastValidator validator,
        Clock clock,
        List<String> journal,
        LimitBreachForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LimitBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LimitBreachForecastStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        LimitBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LimitBreachForecastStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        LimitBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach forecast %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LimitBreachForecast item : store.list()) {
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
