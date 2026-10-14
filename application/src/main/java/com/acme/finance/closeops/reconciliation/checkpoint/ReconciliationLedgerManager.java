package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves reconciliation ledgers through their life cycle and keeps a journal of what it did. */
public record ReconciliationLedgerManager(
        ReconciliationLedgerStore store,
        ReconciliationLedgerValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ReconciliationLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ReconciliationLedgerStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        ReconciliationLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ReconciliationLedgerStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ReconciliationLedger item : store.list()) {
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
