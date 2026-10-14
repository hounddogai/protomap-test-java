package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default purchase card preferences through their life cycle and keeps a journal of what it did. */
public record DefaultPurchaseCardPreferenceManager(
        DefaultPurchaseCardPreferenceStore store,
        DefaultPurchaseCardPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        DefaultPurchaseCardPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        DefaultPurchaseCardPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default purchase card preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultPurchaseCardPreferenceStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        DefaultPurchaseCardPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default purchase card preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultPurchaseCardPreferenceStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        DefaultPurchaseCardPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default purchase card preference %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (DefaultPurchaseCardPreference item : store.list()) {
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
