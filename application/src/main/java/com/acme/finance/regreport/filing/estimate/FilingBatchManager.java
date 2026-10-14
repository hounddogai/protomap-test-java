package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves filing batches through their life cycle and keeps a journal of what it did. */
public record FilingBatchManager(
        FilingBatchStore store,
        FilingBatchValidator validator,
        Clock clock,
        List<String> journal,
        FilingBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        FilingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FilingBatchStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        FilingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FilingBatchStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        FilingBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing batch %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FilingBatch item : store.list()) {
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
