package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched performance obligation cycles through their life cycle and keeps a journal of what it did. */
public record BatchedPerformanceObligationCycleManager(
        BatchedPerformanceObligationCycleStore store,
        BatchedPerformanceObligationCycleValidator validator,
        Clock clock,
        List<String> journal,
        BatchedPerformanceObligationCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedPerformanceObligationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPerformanceObligationCycleStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        BatchedPerformanceObligationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPerformanceObligationCycleStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        BatchedPerformanceObligationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation cycle %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedPerformanceObligationCycle item : store.list()) {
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
