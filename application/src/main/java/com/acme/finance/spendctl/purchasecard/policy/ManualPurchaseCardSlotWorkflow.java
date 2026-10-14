package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual purchase card slots through their life cycle and keeps a journal of what it did. */
public record ManualPurchaseCardSlotWorkflow(
        ManualPurchaseCardSlotStore store,
        ManualPurchaseCardSlotValidator validator,
        Clock clock,
        List<String> journal,
        ManualPurchaseCardSlotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ManualPurchaseCardSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualPurchaseCardSlotStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        ManualPurchaseCardSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualPurchaseCardSlotStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        ManualPurchaseCardSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual purchase card slot %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ManualPurchaseCardSlot item : store.list()) {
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
