package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending receipt batches through their life cycle and keeps a journal of what it did. */
public record PendingReceiptBatchDesk(
        PendingReceiptBatchStore store,
        PendingReceiptBatchValidator validator,
        Clock clock,
        List<String> journal,
        PendingReceiptBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PendingReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingReceiptBatchStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        PendingReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingReceiptBatchStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        PendingReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending receipt batch %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PendingReceiptBatch item : store.list()) {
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
