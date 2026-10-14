package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves bank statement baselines through their life cycle and keeps a journal of what it did. */
public record BankStatementBaselineWorkflow(
        BankStatementBaselineStore store,
        BankStatementBaselineValidator validator,
        Clock clock,
        List<String> journal,
        BankStatementBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BankStatementBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BankStatementBaselineStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        BankStatementBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BankStatementBaselineStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        BankStatementBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement baseline %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (BankStatementBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
