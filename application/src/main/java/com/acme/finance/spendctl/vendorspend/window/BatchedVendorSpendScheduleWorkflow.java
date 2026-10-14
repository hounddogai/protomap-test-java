package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched vendor spend schedules through their life cycle and keeps a journal of what it did. */
public record BatchedVendorSpendScheduleWorkflow(
        BatchedVendorSpendScheduleStore store,
        BatchedVendorSpendScheduleValidator validator,
        Clock clock,
        List<String> journal,
        BatchedVendorSpendScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BatchedVendorSpendSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched vendor spend schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedVendorSpendScheduleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        BatchedVendorSpendSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched vendor spend schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedVendorSpendScheduleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        BatchedVendorSpendSchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched vendor spend schedule %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (BatchedVendorSpendSchedule item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
