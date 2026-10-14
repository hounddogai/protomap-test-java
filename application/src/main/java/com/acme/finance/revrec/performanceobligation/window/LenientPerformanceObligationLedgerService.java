package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient performance obligation ledgers through their life cycle and keeps a journal of what it did. */
public record LenientPerformanceObligationLedgerService(
        LenientPerformanceObligationLedgerStore store,
        LenientPerformanceObligationLedgerValidator validator,
        Clock clock,
        List<String> journal,
        LenientPerformanceObligationLedgerEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LenientPerformanceObligationLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient performance obligation ledger %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientPerformanceObligationLedgerStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        LenientPerformanceObligationLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient performance obligation ledger %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientPerformanceObligationLedgerStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        LenientPerformanceObligationLedger item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient performance obligation ledger %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LenientPerformanceObligationLedger item : store.list()) {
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
