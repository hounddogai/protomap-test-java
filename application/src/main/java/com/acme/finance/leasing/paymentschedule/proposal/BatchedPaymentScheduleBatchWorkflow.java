package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched payment schedule batches through their life cycle and keeps a journal of what it did. */
public record BatchedPaymentScheduleBatchWorkflow(
        BatchedPaymentScheduleBatchStore store,
        BatchedPaymentScheduleBatchValidator validator,
        Clock clock,
        List<String> journal,
        BatchedPaymentScheduleBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedPaymentScheduleBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched payment schedule batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPaymentScheduleBatchStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void complete(String code, String reason) {
        BatchedPaymentScheduleBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched payment schedule batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPaymentScheduleBatchStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        BatchedPaymentScheduleBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched payment schedule batch %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (BatchedPaymentScheduleBatch item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
