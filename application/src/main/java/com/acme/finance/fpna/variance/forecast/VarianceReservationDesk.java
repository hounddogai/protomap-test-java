package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves variance reservations through their life cycle and keeps a journal of what it did. */
public record VarianceReservationDesk(
        VarianceReservationStore store,
        VarianceReservationValidator validator,
        Clock clock,
        List<String> journal,
        VarianceReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        VarianceReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VarianceReservationStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        VarianceReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VarianceReservationStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        VarianceReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance reservation %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (VarianceReservation item : store.list()) {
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
