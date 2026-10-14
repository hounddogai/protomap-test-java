package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves amortization budgets through their life cycle and keeps a journal of what it did. */
public record AmortizationBudgetDesk(
        AmortizationBudgetStore store,
        AmortizationBudgetValidator validator,
        Clock clock,
        List<String> journal,
        AmortizationBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AmortizationBudgetStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        AmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AmortizationBudgetStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        AmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization budget %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (AmortizationBudget item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
