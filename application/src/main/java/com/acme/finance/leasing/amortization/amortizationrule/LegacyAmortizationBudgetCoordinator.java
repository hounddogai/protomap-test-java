package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy amortization budgets through their life cycle and keeps a journal of what it did. */
public record LegacyAmortizationBudgetCoordinator(
        LegacyAmortizationBudgetStore store,
        LegacyAmortizationBudgetValidator validator,
        Clock clock,
        List<String> journal,
        LegacyAmortizationBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy amortization budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAmortizationBudgetStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        LegacyAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy amortization budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAmortizationBudgetStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        LegacyAmortizationBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy amortization budget %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyAmortizationBudget item : store.list()) {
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
