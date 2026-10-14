package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global covenant reservations through their life cycle and keeps a journal of what it did. */
public record GlobalCovenantReservationService(
        GlobalCovenantReservationStore store,
        GlobalCovenantReservationValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        GlobalCovenantReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global covenant reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalCovenantReservationStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        GlobalCovenantReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global covenant reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalCovenantReservationStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (GlobalCovenantReservation item : store.list()) {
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
