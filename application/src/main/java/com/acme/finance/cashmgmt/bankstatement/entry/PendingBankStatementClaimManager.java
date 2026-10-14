package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending bank statement claims through their life cycle and keeps a journal of what it did. */
public record PendingBankStatementClaimManager(
        PendingBankStatementClaimStore store,
        PendingBankStatementClaimValidator validator,
        Clock clock,
        List<String> journal,
        PendingBankStatementClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingBankStatementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending bank statement claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingBankStatementClaimStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        PendingBankStatementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending bank statement claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingBankStatementClaimStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        PendingBankStatementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending bank statement claim %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingBankStatementClaim item : store.list()) {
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
