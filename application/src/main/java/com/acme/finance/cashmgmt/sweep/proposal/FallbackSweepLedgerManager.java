package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback sweep ledgers through their life cycle and keeps a journal of what it did. */
public record FallbackSweepLedgerManager(
        FallbackSweepLedgerStore store,
        FallbackSweepLedgerValidator validator,
        Clock clock,
        List<String> journal,
        FallbackSweepLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackSweepLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback sweep ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackSweepLedgerStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        FallbackSweepLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback sweep ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackSweepLedgerStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        FallbackSweepLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback sweep ledger %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackSweepLedger item : store.list()) {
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
