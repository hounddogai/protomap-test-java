package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves exposure forecasts through their life cycle and keeps a journal of what it did. */
public record ExposureForecastCoordinator(
        ExposureForecastStore store,
        ExposureForecastValidator validator,
        Clock clock,
        List<String> journal,
        ExposureForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ExposureForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ExposureForecastStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        ExposureForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ExposureForecastStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        ExposureForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure forecast %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ExposureForecast item : store.list()) {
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
