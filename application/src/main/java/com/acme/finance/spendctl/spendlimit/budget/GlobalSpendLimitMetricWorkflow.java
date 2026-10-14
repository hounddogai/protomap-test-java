package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global spend limit metrics through their life cycle and keeps a journal of what it did. */
public record GlobalSpendLimitMetricWorkflow(
        GlobalSpendLimitMetricStore store,
        GlobalSpendLimitMetricValidator validator,
        Clock clock,
        List<String> journal,
        GlobalSpendLimitMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global spend limit metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalSpendLimitMetricStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        GlobalSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global spend limit metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalSpendLimitMetricStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        GlobalSpendLimitMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global spend limit metric %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalSpendLimitMetric item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
