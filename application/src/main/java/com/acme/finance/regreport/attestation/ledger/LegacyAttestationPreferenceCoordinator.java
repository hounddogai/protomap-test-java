package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy attestation preferences through their life cycle and keeps a journal of what it did. */
public record LegacyAttestationPreferenceCoordinator(
        LegacyAttestationPreferenceStore store,
        LegacyAttestationPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        LegacyAttestationPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LegacyAttestationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAttestationPreferenceStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        LegacyAttestationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAttestationPreferenceStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        LegacyAttestationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy attestation preference %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyAttestationPreference item : store.list()) {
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
