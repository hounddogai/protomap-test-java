package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal amortization budgets through their life cycle and keeps a journal of what it did. */
public record SeasonalAmortizationBudgetCoordinator(
        SeasonalAmortizationBudgetStore store,
        SeasonalAmortizationBudgetValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalAmortizationBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        SeasonalAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal amortization budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalAmortizationBudgetStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        SeasonalAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal amortization budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalAmortizationBudgetStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        SeasonalAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal amortization budget %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (SeasonalAmortizationBudget item : store.list()) {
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
