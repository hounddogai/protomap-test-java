package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive bank statement quotas through their life cycle and keeps a journal of what it did. */
public record AdaptiveBankStatementQuotaDesk(
        AdaptiveBankStatementQuotaStore store,
        AdaptiveBankStatementQuotaValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveBankStatementQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AdaptiveBankStatementQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive bank statement quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveBankStatementQuotaStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        AdaptiveBankStatementQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive bank statement quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveBankStatementQuotaStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        AdaptiveBankStatementQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive bank statement quota %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptiveBankStatementQuota item : store.list()) {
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
