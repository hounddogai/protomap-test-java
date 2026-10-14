package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive bank statement claims through their life cycle and keeps a journal of what it did. */
public record AdaptiveBankStatementClaimService(
        AdaptiveBankStatementClaimStore store,
        AdaptiveBankStatementClaimValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AdaptiveBankStatementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive bank statement claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveBankStatementClaimStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        AdaptiveBankStatementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive bank statement claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveBankStatementClaimStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AdaptiveBankStatementClaim item : store.list()) {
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
