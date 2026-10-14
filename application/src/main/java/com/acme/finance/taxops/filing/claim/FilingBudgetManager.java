package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves filing budgets through their life cycle and keeps a journal of what it did. */
public record FilingBudgetManager(
        FilingBudgetStore store,
        FilingBudgetValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        FilingBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FilingBudgetStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        FilingBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FilingBudgetStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FilingBudget item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
