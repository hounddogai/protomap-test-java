package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal capital call reservations through their life cycle and keeps a journal of what it did. */
public record SeasonalCapitalCallReservationDesk(
        SeasonalCapitalCallReservationStore store,
        SeasonalCapitalCallReservationValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalCapitalCallReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SeasonalCapitalCallReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal capital call reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalCapitalCallReservationStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        SeasonalCapitalCallReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal capital call reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalCapitalCallReservationStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        SeasonalCapitalCallReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal capital call reservation %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (SeasonalCapitalCallReservation item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
