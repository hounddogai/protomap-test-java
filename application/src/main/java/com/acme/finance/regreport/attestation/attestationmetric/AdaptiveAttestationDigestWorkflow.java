package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive attestation digests through their life cycle and keeps a journal of what it did. */
public record AdaptiveAttestationDigestWorkflow(
        AdaptiveAttestationDigestStore store,
        AdaptiveAttestationDigestValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveAttestationDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AdaptiveAttestationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive attestation digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveAttestationDigestStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        AdaptiveAttestationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive attestation digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveAttestationDigestStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        AdaptiveAttestationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive attestation digest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AdaptiveAttestationDigest item : store.list()) {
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
