package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves withholding quotas through their life cycle and keeps a journal of what it did. */
public record WithholdingQuotaCoordinator(
        WithholdingQuotaStore store,
        WithholdingQuotaValidator validator,
        Clock clock,
        List<String> journal,
        WithholdingQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WithholdingQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WithholdingQuotaStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        WithholdingQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WithholdingQuotaStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        WithholdingQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding quota %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (WithholdingQuota item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
