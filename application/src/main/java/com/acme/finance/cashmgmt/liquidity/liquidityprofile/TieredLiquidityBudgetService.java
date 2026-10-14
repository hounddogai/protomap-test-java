package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered liquidity budgets through their life cycle and keeps a journal of what it did. */
public record TieredLiquidityBudgetService(
        TieredLiquidityBudgetStore store,
        TieredLiquidityBudgetValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        TieredLiquidityBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered liquidity budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredLiquidityBudgetStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        TieredLiquidityBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered liquidity budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredLiquidityBudgetStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TieredLiquidityBudget item : store.list()) {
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
