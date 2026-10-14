package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled period close allocations through their life cycle and keeps a journal of what it did. */
public record ScheduledPeriodCloseAllocationWorkflow(
        ScheduledPeriodCloseAllocationStore store,
        ScheduledPeriodCloseAllocationValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledPeriodCloseAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ScheduledPeriodCloseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled period close allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledPeriodCloseAllocationStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        ScheduledPeriodCloseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled period close allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledPeriodCloseAllocationStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        ScheduledPeriodCloseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled period close allocation %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduledPeriodCloseAllocation item : store.list()) {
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
