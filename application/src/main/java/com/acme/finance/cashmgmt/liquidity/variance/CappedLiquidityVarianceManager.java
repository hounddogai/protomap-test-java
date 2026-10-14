package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped liquidity variances through their life cycle and keeps a journal of what it did. */
public record CappedLiquidityVarianceManager(
        CappedLiquidityVarianceStore store,
        CappedLiquidityVarianceValidator validator,
        Clock clock,
        List<String> journal,
        CappedLiquidityVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        CappedLiquidityVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped liquidity variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedLiquidityVarianceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        CappedLiquidityVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped liquidity variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedLiquidityVarianceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        CappedLiquidityVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped liquidity variance %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CappedLiquidityVariance item : store.list()) {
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
