package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted amortization reservations through their life cycle and keeps a journal of what it did. */
public record WeightedAmortizationReservationService(
        WeightedAmortizationReservationStore store,
        WeightedAmortizationReservationValidator validator,
        Clock clock,
        List<String> journal,
        WeightedAmortizationReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        WeightedAmortizationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted amortization reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedAmortizationReservationStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        WeightedAmortizationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted amortization reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedAmortizationReservationStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        WeightedAmortizationReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted amortization reservation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (WeightedAmortizationReservation item : store.list()) {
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
