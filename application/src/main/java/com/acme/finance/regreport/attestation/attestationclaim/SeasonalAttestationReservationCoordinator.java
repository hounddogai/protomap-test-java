package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal attestation reservations through their life cycle and keeps a journal of what it did. */
public record SeasonalAttestationReservationCoordinator(
        SeasonalAttestationReservationStore store,
        SeasonalAttestationReservationValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        SeasonalAttestationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal attestation reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalAttestationReservationStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        SeasonalAttestationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal attestation reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalAttestationReservationStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (SeasonalAttestationReservation item : store.list()) {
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
