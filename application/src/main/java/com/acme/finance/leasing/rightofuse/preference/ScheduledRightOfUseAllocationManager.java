package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled right of use allocations through their life cycle and keeps a journal of what it did. */
public record ScheduledRightOfUseAllocationManager(
        ScheduledRightOfUseAllocationStore store,
        ScheduledRightOfUseAllocationValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledRightOfUseAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledRightOfUseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled right of use allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledRightOfUseAllocationStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        ScheduledRightOfUseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled right of use allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledRightOfUseAllocationStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        ScheduledRightOfUseAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled right of use allocation %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ScheduledRightOfUseAllocation item : store.list()) {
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
