package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy allocation baselines through their life cycle and keeps a journal of what it did. */
public record LegacyAllocationBaselineService(
        LegacyAllocationBaselineStore store,
        LegacyAllocationBaselineValidator validator,
        Clock clock,
        List<String> journal,
        LegacyAllocationBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyAllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAllocationBaselineStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        LegacyAllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAllocationBaselineStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        LegacyAllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation baseline %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyAllocationBaseline item : store.list()) {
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
