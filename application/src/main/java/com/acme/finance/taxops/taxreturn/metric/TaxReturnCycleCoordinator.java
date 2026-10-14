package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax return cycles through their life cycle and keeps a journal of what it did. */
public record TaxReturnCycleCoordinator(
        TaxReturnCycleStore store,
        TaxReturnCycleValidator validator,
        Clock clock,
        List<String> journal,
        TaxReturnCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TaxReturnCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxReturnCycleStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        TaxReturnCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxReturnCycleStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        TaxReturnCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return cycle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TaxReturnCycle item : store.list()) {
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
