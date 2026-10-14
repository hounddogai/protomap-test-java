package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled nexus ledgers through their life cycle and keeps a journal of what it did. */
public record ScheduledNexusLedgerDesk(
        ScheduledNexusLedgerStore store,
        ScheduledNexusLedgerValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ScheduledNexusLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled nexus ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledNexusLedgerStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        ScheduledNexusLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled nexus ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledNexusLedgerStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ScheduledNexusLedger item : store.list()) {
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
