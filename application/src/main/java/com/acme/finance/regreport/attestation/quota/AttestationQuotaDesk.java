package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves attestation quotas through their life cycle and keeps a journal of what it did. */
public record AttestationQuotaDesk(
        AttestationQuotaStore store,
        AttestationQuotaValidator validator,
        Clock clock,
        List<String> journal,
        AttestationQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AttestationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AttestationQuotaStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        AttestationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AttestationQuotaStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        AttestationQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation quota %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AttestationQuota item : store.list()) {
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
