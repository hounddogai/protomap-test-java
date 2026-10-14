package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched fund metrics through their life cycle and keeps a journal of what it did. */
public record BatchedFundMetricCoordinator(
        BatchedFundMetricStore store,
        BatchedFundMetricValidator validator,
        Clock clock,
        List<String> journal,
        BatchedFundMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedFundMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched fund metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedFundMetricStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void complete(String code, String reason) {
        BatchedFundMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched fund metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedFundMetricStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedFundMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched fund metric %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (BatchedFundMetric item : store.list()) {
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
