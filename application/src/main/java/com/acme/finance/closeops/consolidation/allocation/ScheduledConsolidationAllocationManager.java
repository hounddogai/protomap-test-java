package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled consolidation allocations through their life cycle and keeps a journal of what it did. */
public record ScheduledConsolidationAllocationManager(
        ScheduledConsolidationAllocationStore store,
        ScheduledConsolidationAllocationValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledConsolidationAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ScheduledConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled consolidation allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledConsolidationAllocationStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        ScheduledConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled consolidation allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledConsolidationAllocationStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        ScheduledConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled consolidation allocation %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledConsolidationAllocation item : store.list()) {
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
