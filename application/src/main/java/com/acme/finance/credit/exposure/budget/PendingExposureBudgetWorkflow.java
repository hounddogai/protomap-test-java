package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending exposure budgets through their life cycle and keeps a journal of what it did. */
public record PendingExposureBudgetWorkflow(
        PendingExposureBudgetStore store,
        PendingExposureBudgetValidator validator,
        Clock clock,
        List<String> journal,
        PendingExposureBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingExposureBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingExposureBudgetStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        PendingExposureBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingExposureBudgetStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        PendingExposureBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure budget %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingExposureBudget item : store.list()) {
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
