package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive forecast rules through their life cycle and keeps a journal of what it did. */
public record AdaptiveForecastRuleManager(
        AdaptiveForecastRuleStore store,
        AdaptiveForecastRuleValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveForecastRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AdaptiveForecastRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive forecast rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveForecastRuleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        AdaptiveForecastRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive forecast rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveForecastRuleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        AdaptiveForecastRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive forecast rule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptiveForecastRule item : store.list()) {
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
