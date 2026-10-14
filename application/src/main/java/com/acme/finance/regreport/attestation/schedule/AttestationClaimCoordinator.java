package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves attestation claims through their life cycle and keeps a journal of what it did. */
public record AttestationClaimCoordinator(
        AttestationClaimStore store,
        AttestationClaimValidator validator,
        Clock clock,
        List<String> journal,
        AttestationClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AttestationClaimStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        AttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AttestationClaimStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        AttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("attestation claim %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AttestationClaim item : store.list()) {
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
