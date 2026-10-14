package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves payment schedule exceptions through their life cycle and keeps a journal of what it did. */
public record PaymentScheduleExceptionWorkflow(
        PaymentScheduleExceptionStore store,
        PaymentScheduleExceptionValidator validator,
        Clock clock,
        List<String> journal,
        PaymentScheduleExceptionEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PaymentScheduleException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PaymentScheduleExceptionStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        PaymentScheduleException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PaymentScheduleExceptionStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        PaymentScheduleException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule exception %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PaymentScheduleException item : store.list()) {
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
