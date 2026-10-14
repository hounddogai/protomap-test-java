package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach cycles through their life cycle and keeps a journal of what it did. */
public record PolicyBreachCycleDesk(
        PolicyBreachCycleStore store,
        PolicyBreachCycleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachCycleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        PolicyBreachCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachCycleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PolicyBreachCycle item : store.list()) {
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
