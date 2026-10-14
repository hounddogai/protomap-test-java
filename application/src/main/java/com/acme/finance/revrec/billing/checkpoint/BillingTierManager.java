package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves billing tiers through their life cycle and keeps a journal of what it did. */
public record BillingTierManager(
        BillingTierStore store,
        BillingTierValidator validator,
        Clock clock,
        List<String> journal,
        BillingTierEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BillingTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BillingTierStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void complete(String code, String reason) {
        BillingTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BillingTierStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        BillingTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing tier %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (BillingTier item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
