package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched rating batches through their life cycle and keeps a journal of what it did. */
public record BatchedRatingBatchCoordinator(
        BatchedRatingBatchStore store,
        BatchedRatingBatchValidator validator,
        Clock clock,
        List<String> journal,
        BatchedRatingBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched rating batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedRatingBatchStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        BatchedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched rating batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedRatingBatchStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched rating batch %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedRatingBatch item : store.list()) {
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
