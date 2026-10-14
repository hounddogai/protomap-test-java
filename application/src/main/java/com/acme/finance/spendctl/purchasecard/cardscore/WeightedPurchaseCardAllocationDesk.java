package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted purchase card allocations through their life cycle and keeps a journal of what it did. */
public record WeightedPurchaseCardAllocationDesk(
        WeightedPurchaseCardAllocationStore store,
        WeightedPurchaseCardAllocationValidator validator,
        Clock clock,
        List<String> journal,
        WeightedPurchaseCardAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WeightedPurchaseCardAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted purchase card allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedPurchaseCardAllocationStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        WeightedPurchaseCardAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted purchase card allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedPurchaseCardAllocationStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        WeightedPurchaseCardAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted purchase card allocation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (WeightedPurchaseCardAllocation item : store.list()) {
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
