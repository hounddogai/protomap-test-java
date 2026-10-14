package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves payment schedule groups through their life cycle and keeps a journal of what it did. */
public record PaymentScheduleGroupWorkflow(
        PaymentScheduleGroupStore store,
        PaymentScheduleGroupValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PaymentScheduleGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PaymentScheduleGroupStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        PaymentScheduleGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("payment schedule group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PaymentScheduleGroupStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PaymentScheduleGroup item : store.list()) {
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
