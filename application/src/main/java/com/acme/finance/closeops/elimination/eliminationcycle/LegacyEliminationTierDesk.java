package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy elimination tiers through their life cycle and keeps a journal of what it did. */
public record LegacyEliminationTierDesk(
        LegacyEliminationTierStore store,
        LegacyEliminationTierValidator validator,
        Clock clock,
        List<String> journal,
        LegacyEliminationTierEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LegacyEliminationTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyEliminationTierStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        LegacyEliminationTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyEliminationTierStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        LegacyEliminationTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy elimination tier %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyEliminationTier item : store.list()) {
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
