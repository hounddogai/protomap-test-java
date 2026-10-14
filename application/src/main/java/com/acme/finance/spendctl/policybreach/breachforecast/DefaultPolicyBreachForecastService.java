package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default policy breach forecasts through their life cycle and keeps a journal of what it did. */
public record DefaultPolicyBreachForecastService(
        DefaultPolicyBreachForecastStore store,
        DefaultPolicyBreachForecastValidator validator,
        Clock clock,
        List<String> journal,
        DefaultPolicyBreachForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultPolicyBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default policy breach forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultPolicyBreachForecastStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        DefaultPolicyBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default policy breach forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultPolicyBreachForecastStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultPolicyBreachForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default policy breach forecast %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultPolicyBreachForecast item : store.list()) {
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
