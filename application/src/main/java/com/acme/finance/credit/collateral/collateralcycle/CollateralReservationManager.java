package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves collateral reservations through their life cycle and keeps a journal of what it did. */
public record CollateralReservationManager(
        CollateralReservationStore store,
        CollateralReservationValidator validator,
        Clock clock,
        List<String> journal,
        CollateralReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CollateralReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CollateralReservationStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        CollateralReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CollateralReservationStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        CollateralReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral reservation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (CollateralReservation item : store.list()) {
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
