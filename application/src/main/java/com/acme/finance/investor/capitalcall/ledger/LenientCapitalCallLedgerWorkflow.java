package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient capital call ledgers through their life cycle and keeps a journal of what it did. */
public record LenientCapitalCallLedgerWorkflow(
        LenientCapitalCallLedgerStore store,
        LenientCapitalCallLedgerValidator validator,
        Clock clock,
        List<String> journal,
        LenientCapitalCallLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        LenientCapitalCallLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient capital call ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientCapitalCallLedgerStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        LenientCapitalCallLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient capital call ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientCapitalCallLedgerStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        LenientCapitalCallLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient capital call ledger %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LenientCapitalCallLedger item : store.list()) {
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
