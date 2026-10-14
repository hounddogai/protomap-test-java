package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered liquidity scores through their life cycle and keeps a journal of what it did. */
public record TieredLiquidityScoreWorkflow(
        TieredLiquidityScoreStore store,
        TieredLiquidityScoreValidator validator,
        Clock clock,
        List<String> journal,
        TieredLiquidityScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TieredLiquidityScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered liquidity score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredLiquidityScoreStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        TieredLiquidityScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered liquidity score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredLiquidityScoreStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        TieredLiquidityScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered liquidity score %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TieredLiquidityScore item : store.list()) {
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
