package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy attestation claims through their life cycle and keeps a journal of what it did. */
public record LegacyAttestationClaimManager(
        LegacyAttestationClaimStore store,
        LegacyAttestationClaimValidator validator,
        Clock clock,
        List<String> journal,
        LegacyAttestationClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyAttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAttestationClaimStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        LegacyAttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAttestationClaimStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        LegacyAttestationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation claim %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyAttestationClaim item : store.list()) {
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
