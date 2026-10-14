package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line ledgers through their life cycle and keeps a journal of what it did. */
public record CreditLineLedgerCoordinator(
        CreditLineLedgerStore store,
        CreditLineLedgerValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CreditLineLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineLedgerStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        CreditLineLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineLedgerStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        CreditLineLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line ledger %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (CreditLineLedger item : store.list()) {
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
