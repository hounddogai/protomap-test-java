package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling attestation overrides through their life cycle and keeps a journal of what it did. */
public record RollingAttestationOverrideCoordinator(
        RollingAttestationOverrideStore store,
        RollingAttestationOverrideValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RollingAttestationOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling attestation override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingAttestationOverrideStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        RollingAttestationOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling attestation override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingAttestationOverrideStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingAttestationOverride item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
