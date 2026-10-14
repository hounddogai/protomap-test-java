package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves reconciliation quotas through their life cycle and keeps a journal of what it did. */
public record ReconciliationQuotaService(
        ReconciliationQuotaStore store,
        ReconciliationQuotaValidator validator,
        Clock clock,
        List<String> journal,
        ReconciliationQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ReconciliationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ReconciliationQuotaStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        ReconciliationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ReconciliationQuotaStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        ReconciliationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("reconciliation quota %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ReconciliationQuota item : store.list()) {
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
