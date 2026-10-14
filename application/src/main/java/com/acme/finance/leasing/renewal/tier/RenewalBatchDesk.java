package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves renewal batches through their life cycle and keeps a journal of what it did. */
public record RenewalBatchDesk(
        RenewalBatchStore store,
        RenewalBatchValidator validator,
        Clock clock,
        List<String> journal,
        RenewalBatchEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RenewalBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal batch %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RenewalBatchStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        RenewalBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal batch %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RenewalBatchStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        RenewalBatch item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal batch %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RenewalBatch item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
