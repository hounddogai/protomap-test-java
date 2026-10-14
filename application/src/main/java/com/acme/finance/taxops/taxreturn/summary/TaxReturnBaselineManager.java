package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax return baselines through their life cycle and keeps a journal of what it did. */
public record TaxReturnBaselineManager(
        TaxReturnBaselineStore store,
        TaxReturnBaselineValidator validator,
        Clock clock,
        List<String> journal,
        TaxReturnBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        TaxReturnBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxReturnBaselineStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        TaxReturnBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxReturnBaselineStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        TaxReturnBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return baseline %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TaxReturnBaseline item : store.list()) {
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
