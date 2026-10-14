package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling submission reservations through their life cycle and keeps a journal of what it did. */
public record RollingSubmissionReservationWorkflow(
        RollingSubmissionReservationStore store,
        RollingSubmissionReservationValidator validator,
        Clock clock,
        List<String> journal,
        RollingSubmissionReservationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingSubmissionReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling submission reservation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingSubmissionReservationStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        RollingSubmissionReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling submission reservation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingSubmissionReservationStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        RollingSubmissionReservation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling submission reservation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingSubmissionReservation item : store.list()) {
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
