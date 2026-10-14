package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted remeasurement batches through their life cycle and keeps a journal of what it did. */
public record WeightedRemeasurementBatchService(
        WeightedRemeasurementBatchStore store,
        WeightedRemeasurementBatchValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WeightedRemeasurementBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted remeasurement batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedRemeasurementBatchStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void complete(String code, String reason) {
        WeightedRemeasurementBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted remeasurement batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedRemeasurementBatchStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (WeightedRemeasurementBatch item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
