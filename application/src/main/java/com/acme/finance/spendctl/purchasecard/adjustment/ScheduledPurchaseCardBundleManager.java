package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled purchase card bundles through their life cycle and keeps a journal of what it did. */
public record ScheduledPurchaseCardBundleManager(
        ScheduledPurchaseCardBundleStore store,
        ScheduledPurchaseCardBundleValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledPurchaseCardBundleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledPurchaseCardBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled purchase card bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledPurchaseCardBundleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        ScheduledPurchaseCardBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled purchase card bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledPurchaseCardBundleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        ScheduledPurchaseCardBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled purchase card bundle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ScheduledPurchaseCardBundle item : store.list()) {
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
