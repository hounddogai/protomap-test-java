package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves journal reservations through their life cycle and keeps a journal of what it did. */
public record JournalReservationWorkflow(
        JournalReservationStore store,
        JournalReservationValidator validator,
        Clock clock,
        List<String> journal,
        JournalReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        JournalReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(JournalReservationStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        JournalReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(JournalReservationStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        JournalReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal reservation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (JournalReservation item : store.list()) {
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
