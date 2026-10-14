package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary contract cycles through their life cycle and keeps a journal of what it did. */
public record PrimaryContractCycleService(
        PrimaryContractCycleStore store,
        PrimaryContractCycleValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryContractCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PrimaryContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary contract cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryContractCycleStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        PrimaryContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary contract cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryContractCycleStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary contract cycle %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PrimaryContractCycle item : store.list()) {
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
