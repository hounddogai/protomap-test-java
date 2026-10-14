package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback attestation thresholds through their life cycle and keeps a journal of what it did. */
public record FallbackAttestationThresholdWorkflow(
        FallbackAttestationThresholdStore store,
        FallbackAttestationThresholdValidator validator,
        Clock clock,
        List<String> journal,
        FallbackAttestationThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackAttestationThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback attestation threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackAttestationThresholdStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        FallbackAttestationThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback attestation threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackAttestationThresholdStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        FallbackAttestationThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback attestation threshold %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FallbackAttestationThreshold item : store.list()) {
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
