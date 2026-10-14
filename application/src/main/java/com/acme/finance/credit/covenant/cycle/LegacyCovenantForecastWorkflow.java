package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy covenant forecasts through their life cycle and keeps a journal of what it did. */
public record LegacyCovenantForecastWorkflow(
        LegacyCovenantForecastStore store,
        LegacyCovenantForecastValidator validator,
        Clock clock,
        List<String> journal,
        LegacyCovenantForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyCovenantForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy covenant forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyCovenantForecastStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        LegacyCovenantForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy covenant forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyCovenantForecastStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        LegacyCovenantForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy covenant forecast %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LegacyCovenantForecast item : store.list()) {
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
