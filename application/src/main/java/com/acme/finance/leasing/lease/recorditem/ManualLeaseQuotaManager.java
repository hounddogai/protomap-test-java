package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual lease quotas through their life cycle and keeps a journal of what it did. */
public record ManualLeaseQuotaManager(
        ManualLeaseQuotaStore store,
        ManualLeaseQuotaValidator validator,
        Clock clock,
        List<String> journal,
        ManualLeaseQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ManualLeaseQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual lease quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualLeaseQuotaStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        ManualLeaseQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual lease quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualLeaseQuotaStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        ManualLeaseQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual lease quota %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ManualLeaseQuota item : store.list()) {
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
