package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted rating batches through their life cycle and keeps a journal of what it did. */
public record WeightedRatingBatchCoordinator(
        WeightedRatingBatchStore store,
        WeightedRatingBatchValidator validator,
        Clock clock,
        List<String> journal,
        WeightedRatingBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        WeightedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted rating batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedRatingBatchStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        WeightedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted rating batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedRatingBatchStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        WeightedRatingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted rating batch %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WeightedRatingBatch item : store.list()) {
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
