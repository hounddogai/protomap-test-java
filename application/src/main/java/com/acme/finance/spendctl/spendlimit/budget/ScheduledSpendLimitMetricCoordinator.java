package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled spend limit metrics through their life cycle and keeps a journal of what it did. */
public record ScheduledSpendLimitMetricCoordinator(
        ScheduledSpendLimitMetricStore store,
        ScheduledSpendLimitMetricValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledSpendLimitMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ScheduledSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled spend limit metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledSpendLimitMetricStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        ScheduledSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled spend limit metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledSpendLimitMetricStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        ScheduledSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled spend limit metric %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledSpendLimitMetric item : store.list()) {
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
