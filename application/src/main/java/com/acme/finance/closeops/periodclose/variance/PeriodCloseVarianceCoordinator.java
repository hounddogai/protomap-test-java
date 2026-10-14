package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close variances through their life cycle and keeps a journal of what it did. */
public record PeriodCloseVarianceCoordinator(
        PeriodCloseVarianceStore store,
        PeriodCloseVarianceValidator validator,
        Clock clock,
        List<String> journal,
        PeriodCloseVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PeriodCloseVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseVarianceStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        PeriodCloseVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseVarianceStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        PeriodCloseVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close variance %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PeriodCloseVariance item : store.list()) {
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
