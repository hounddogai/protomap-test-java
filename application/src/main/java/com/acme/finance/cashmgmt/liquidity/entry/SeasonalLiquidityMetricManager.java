package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal liquidity metrics through their life cycle and keeps a journal of what it did. */
public record SeasonalLiquidityMetricManager(
        SeasonalLiquidityMetricStore store,
        SeasonalLiquidityMetricValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SeasonalLiquidityMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal liquidity metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalLiquidityMetricStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        SeasonalLiquidityMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal liquidity metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalLiquidityMetricStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (SeasonalLiquidityMetric item : store.list()) {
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
