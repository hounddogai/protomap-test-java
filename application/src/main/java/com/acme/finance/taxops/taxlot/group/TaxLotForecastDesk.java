package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax lot forecasts through their life cycle and keeps a journal of what it did. */
public record TaxLotForecastDesk(
        TaxLotForecastStore store,
        TaxLotForecastValidator validator,
        Clock clock,
        List<String> journal,
        TaxLotForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TaxLotForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxLotForecastStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        TaxLotForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxLotForecastStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        TaxLotForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot forecast %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TaxLotForecast item : store.list()) {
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
