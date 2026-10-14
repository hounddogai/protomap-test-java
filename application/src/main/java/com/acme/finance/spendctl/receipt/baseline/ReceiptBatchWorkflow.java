package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves receipt batches through their life cycle and keeps a journal of what it did. */
public record ReceiptBatchWorkflow(
        ReceiptBatchStore store,
        ReceiptBatchValidator validator,
        Clock clock,
        List<String> journal,
        ReceiptBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("receipt batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ReceiptBatchStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        ReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("receipt batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ReceiptBatchStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        ReceiptBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("receipt batch %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ReceiptBatch item : store.list()) {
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
