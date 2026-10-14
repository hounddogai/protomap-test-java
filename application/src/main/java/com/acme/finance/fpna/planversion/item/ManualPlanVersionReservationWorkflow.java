package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual plan version reservations through their life cycle and keeps a journal of what it did. */
public record ManualPlanVersionReservationWorkflow(
        ManualPlanVersionReservationStore store,
        ManualPlanVersionReservationValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ManualPlanVersionReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual plan version reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualPlanVersionReservationStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        ManualPlanVersionReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual plan version reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualPlanVersionReservationStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ManualPlanVersionReservation item : store.list()) {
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
