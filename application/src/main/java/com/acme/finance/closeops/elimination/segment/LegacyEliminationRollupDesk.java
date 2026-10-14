package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy elimination rollups through their life cycle and keeps a journal of what it did. */
public record LegacyEliminationRollupDesk(
        LegacyEliminationRollupStore store,
        LegacyEliminationRollupValidator validator,
        Clock clock,
        List<String> journal,
        LegacyEliminationRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyEliminationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyEliminationRollupStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        LegacyEliminationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyEliminationRollupStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        LegacyEliminationRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination rollup %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyEliminationRollup item : store.list()) {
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
