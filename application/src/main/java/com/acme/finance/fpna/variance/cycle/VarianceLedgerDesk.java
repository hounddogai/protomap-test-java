package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves variance ledgers through their life cycle and keeps a journal of what it did. */
public record VarianceLedgerDesk(
        VarianceLedgerStore store,
        VarianceLedgerValidator validator,
        Clock clock,
        List<String> journal,
        VarianceLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        VarianceLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VarianceLedgerStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        VarianceLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VarianceLedgerStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        VarianceLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance ledger %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (VarianceLedger item : store.list()) {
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
