package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves accrual budgets through their life cycle and keeps a journal of what it did. */
public record AccrualBudgetManager(
        AccrualBudgetStore store,
        AccrualBudgetValidator validator,
        Clock clock,
        List<String> journal,
        AccrualBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AccrualBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AccrualBudgetStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        AccrualBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AccrualBudgetStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        AccrualBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual budget %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AccrualBudget item : store.list()) {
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
