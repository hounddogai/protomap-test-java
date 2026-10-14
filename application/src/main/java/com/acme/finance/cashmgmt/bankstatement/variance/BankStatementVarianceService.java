package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves bank statement variances through their life cycle and keeps a journal of what it did. */
public record BankStatementVarianceService(
        BankStatementVarianceStore store,
        BankStatementVarianceValidator validator,
        Clock clock,
        List<String> journal,
        BankStatementVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BankStatementVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BankStatementVarianceStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        BankStatementVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BankStatementVarianceStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        BankStatementVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement variance %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BankStatementVariance item : store.list()) {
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
