package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy policy breach cycles through their life cycle and keeps a journal of what it did. */
public record LegacyPolicyBreachCycleService(
        LegacyPolicyBreachCycleStore store,
        LegacyPolicyBreachCycleValidator validator,
        Clock clock,
        List<String> journal,
        LegacyPolicyBreachCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyPolicyBreachCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy policy breach cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyPolicyBreachCycleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        LegacyPolicyBreachCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy policy breach cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyPolicyBreachCycleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        LegacyPolicyBreachCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy policy breach cycle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (LegacyPolicyBreachCycle item : store.list()) {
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
