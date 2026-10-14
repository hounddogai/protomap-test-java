package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy liquidity thresholds through their life cycle and keeps a journal of what it did. */
public record LegacyLiquidityThresholdService(
        LegacyLiquidityThresholdStore store,
        LegacyLiquidityThresholdValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyLiquidityThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy liquidity threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyLiquidityThresholdStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        LegacyLiquidityThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy liquidity threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyLiquidityThresholdStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyLiquidityThreshold item : store.list()) {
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
