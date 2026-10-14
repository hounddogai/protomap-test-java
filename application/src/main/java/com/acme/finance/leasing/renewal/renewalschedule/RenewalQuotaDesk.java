package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves renewal quotas through their life cycle and keeps a journal of what it did. */
public record RenewalQuotaDesk(
        RenewalQuotaStore store,
        RenewalQuotaValidator validator,
        Clock clock,
        List<String> journal,
        RenewalQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RenewalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RenewalQuotaStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        RenewalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RenewalQuotaStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        RenewalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal quota %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RenewalQuota item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
