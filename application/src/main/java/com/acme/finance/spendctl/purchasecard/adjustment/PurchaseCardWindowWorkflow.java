package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves purchase card windows through their life cycle and keeps a journal of what it did. */
public record PurchaseCardWindowWorkflow(
        PurchaseCardWindowStore store,
        PurchaseCardWindowValidator validator,
        Clock clock,
        List<String> journal,
        PurchaseCardWindowEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PurchaseCardWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("purchase card window %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PurchaseCardWindowStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        PurchaseCardWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("purchase card window %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PurchaseCardWindowStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        PurchaseCardWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("purchase card window %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PurchaseCardWindow item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
