package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves withholding reservations through their life cycle and keeps a journal of what it did. */
public record WithholdingReservationWorkflow(
        WithholdingReservationStore store,
        WithholdingReservationValidator validator,
        Clock clock,
        List<String> journal,
        WithholdingReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        WithholdingReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WithholdingReservationStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        WithholdingReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WithholdingReservationStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        WithholdingReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding reservation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WithholdingReservation item : store.list()) {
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
