package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched performance obligation targets through their life cycle and keeps a journal of what it did. */
public record BatchedPerformanceObligationTargetDesk(
        BatchedPerformanceObligationTargetStore store,
        BatchedPerformanceObligationTargetValidator validator,
        Clock clock,
        List<String> journal,
        BatchedPerformanceObligationTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedPerformanceObligationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPerformanceObligationTargetStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        BatchedPerformanceObligationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPerformanceObligationTargetStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        BatchedPerformanceObligationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched performance obligation target %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedPerformanceObligationTarget item : store.list()) {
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
