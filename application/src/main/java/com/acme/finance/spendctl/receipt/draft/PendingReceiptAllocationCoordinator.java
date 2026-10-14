package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending receipt allocations through their life cycle and keeps a journal of what it did. */
public record PendingReceiptAllocationCoordinator(
        PendingReceiptAllocationStore store,
        PendingReceiptAllocationValidator validator,
        Clock clock,
        List<String> journal,
        PendingReceiptAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PendingReceiptAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingReceiptAllocationStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        PendingReceiptAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingReceiptAllocationStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        PendingReceiptAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt allocation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingReceiptAllocation item : store.list()) {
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
