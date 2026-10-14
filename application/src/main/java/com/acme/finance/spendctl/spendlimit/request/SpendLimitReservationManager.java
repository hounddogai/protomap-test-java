package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves spend limit reservations through their life cycle and keeps a journal of what it did. */
public record SpendLimitReservationManager(
        SpendLimitReservationStore store,
        SpendLimitReservationValidator validator,
        Clock clock,
        List<String> journal,
        SpendLimitReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        SpendLimitReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SpendLimitReservationStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        SpendLimitReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SpendLimitReservationStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        SpendLimitReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit reservation %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SpendLimitReservation item : store.list()) {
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
