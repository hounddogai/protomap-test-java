package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax return audits through their life cycle and keeps a journal of what it did. */
public record TaxReturnAuditManager(
        TaxReturnAuditStore store,
        TaxReturnAuditValidator validator,
        Clock clock,
        List<String> journal,
        TaxReturnAuditEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TaxReturnAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return audit %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxReturnAuditStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        TaxReturnAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return audit %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxReturnAuditStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        TaxReturnAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return audit %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TaxReturnAudit item : store.list()) {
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
