package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves payment schedule allocations through their life cycle and keeps a journal of what it did. */
public record PaymentScheduleAllocationManager(
        PaymentScheduleAllocationStore store,
        PaymentScheduleAllocationValidator validator,
        Clock clock,
        List<String> journal,
        PaymentScheduleAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PaymentScheduleAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PaymentScheduleAllocationStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        PaymentScheduleAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PaymentScheduleAllocationStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        PaymentScheduleAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule allocation %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PaymentScheduleAllocation item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
