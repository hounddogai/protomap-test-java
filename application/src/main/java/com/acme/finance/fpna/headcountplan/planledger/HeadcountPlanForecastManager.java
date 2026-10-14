package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves headcount plan forecasts through their life cycle and keeps a journal of what it did. */
public record HeadcountPlanForecastManager(
        HeadcountPlanForecastStore store,
        HeadcountPlanForecastValidator validator,
        Clock clock,
        List<String> journal,
        HeadcountPlanForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        HeadcountPlanForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(HeadcountPlanForecastStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        HeadcountPlanForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(HeadcountPlanForecastStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        HeadcountPlanForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("headcount plan forecast %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (HeadcountPlanForecast item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
