package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched schedule ledgers through their life cycle and keeps a journal of what it did. */
public record BatchedScheduleLedgerCoordinator(
        BatchedScheduleLedgerStore store,
        BatchedScheduleLedgerValidator validator,
        Clock clock,
        List<String> journal,
        BatchedScheduleLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedScheduleLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched schedule ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedScheduleLedgerStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        BatchedScheduleLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched schedule ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedScheduleLedgerStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        BatchedScheduleLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched schedule ledger %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedScheduleLedger item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
