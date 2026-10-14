package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback receipt budgets through their life cycle and keeps a journal of what it did. */
public record FallbackReceiptBudgetService(
        FallbackReceiptBudgetStore store,
        FallbackReceiptBudgetValidator validator,
        Clock clock,
        List<String> journal,
        FallbackReceiptBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        FallbackReceiptBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback receipt budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackReceiptBudgetStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        FallbackReceiptBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback receipt budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackReceiptBudgetStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackReceiptBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback receipt budget %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackReceiptBudget item : store.list()) {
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
