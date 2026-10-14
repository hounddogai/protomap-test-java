package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy bank statement rules through their life cycle and keeps a journal of what it did. */
public record LegacyBankStatementRuleService(
        LegacyBankStatementRuleStore store,
        LegacyBankStatementRuleValidator validator,
        Clock clock,
        List<String> journal,
        LegacyBankStatementRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        LegacyBankStatementRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy bank statement rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyBankStatementRuleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        LegacyBankStatementRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy bank statement rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyBankStatementRuleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        LegacyBankStatementRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy bank statement rule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LegacyBankStatementRule item : store.list()) {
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
