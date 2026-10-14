package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global liquidity mappings through their life cycle and keeps a journal of what it did. */
public record GlobalLiquidityMappingManager(
        GlobalLiquidityMappingStore store,
        GlobalLiquidityMappingValidator validator,
        Clock clock,
        List<String> journal,
        GlobalLiquidityMappingEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalLiquidityMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global liquidity mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalLiquidityMappingStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        GlobalLiquidityMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global liquidity mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalLiquidityMappingStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        GlobalLiquidityMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global liquidity mapping %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalLiquidityMapping item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
