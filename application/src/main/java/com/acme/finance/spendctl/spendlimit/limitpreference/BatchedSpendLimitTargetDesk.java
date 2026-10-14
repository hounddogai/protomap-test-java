package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched spend limit targets through their life cycle and keeps a journal of what it did. */
public record BatchedSpendLimitTargetDesk(
        BatchedSpendLimitTargetStore store,
        BatchedSpendLimitTargetValidator validator,
        Clock clock,
        List<String> journal,
        BatchedSpendLimitTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedSpendLimitTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched spend limit target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedSpendLimitTargetStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        BatchedSpendLimitTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched spend limit target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedSpendLimitTargetStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedSpendLimitTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched spend limit target %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (BatchedSpendLimitTarget item : store.list()) {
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
