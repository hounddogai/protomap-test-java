package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves allocation baselines through their life cycle and keeps a journal of what it did. */
public record AllocationBaselineCoordinator(
        AllocationBaselineStore store,
        AllocationBaselineValidator validator,
        Clock clock,
        List<String> journal,
        AllocationBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AllocationBaselineStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        AllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AllocationBaselineStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        AllocationBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation baseline %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AllocationBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
