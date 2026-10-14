package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict performance obligation plans through their life cycle and keeps a journal of what it did. */
public record StrictPerformanceObligationPlanWorkflow(
        StrictPerformanceObligationPlanStore store,
        StrictPerformanceObligationPlanValidator validator,
        Clock clock,
        List<String> journal,
        StrictPerformanceObligationPlanEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        StrictPerformanceObligationPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict performance obligation plan %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictPerformanceObligationPlanStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void complete(String code, String reason) {
        StrictPerformanceObligationPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict performance obligation plan %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictPerformanceObligationPlanStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        StrictPerformanceObligationPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict performance obligation plan %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StrictPerformanceObligationPlan item : store.list()) {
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
