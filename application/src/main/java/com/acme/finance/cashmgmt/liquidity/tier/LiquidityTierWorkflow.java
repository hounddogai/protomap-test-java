package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves liquidity tiers through their life cycle and keeps a journal of what it did. */
public record LiquidityTierWorkflow(
        LiquidityTierStore store,
        LiquidityTierValidator validator,
        Clock clock,
        List<String> journal,
        LiquidityTierEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LiquidityTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LiquidityTierStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        LiquidityTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LiquidityTierStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        LiquidityTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity tier %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LiquidityTier item : store.list()) {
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
