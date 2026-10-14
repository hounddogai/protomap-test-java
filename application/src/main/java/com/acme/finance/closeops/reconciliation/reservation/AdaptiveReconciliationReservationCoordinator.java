package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive reconciliation reservations through their life cycle and keeps a journal of what it did. */
public record AdaptiveReconciliationReservationCoordinator(
        AdaptiveReconciliationReservationStore store,
        AdaptiveReconciliationReservationValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveReconciliationReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AdaptiveReconciliationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive reconciliation reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveReconciliationReservationStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        AdaptiveReconciliationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive reconciliation reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveReconciliationReservationStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        AdaptiveReconciliationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive reconciliation reservation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AdaptiveReconciliationReservation item : store.list()) {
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
