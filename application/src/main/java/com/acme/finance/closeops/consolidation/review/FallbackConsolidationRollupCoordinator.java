package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback consolidation rollups through their life cycle and keeps a journal of what it did. */
public record FallbackConsolidationRollupCoordinator(
        FallbackConsolidationRollupStore store,
        FallbackConsolidationRollupValidator validator,
        Clock clock,
        List<String> journal,
        FallbackConsolidationRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackConsolidationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackConsolidationRollupStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        FallbackConsolidationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackConsolidationRollupStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackConsolidationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation rollup %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FallbackConsolidationRollup item : store.list()) {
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
