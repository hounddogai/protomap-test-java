package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling sweep allocations through their life cycle and keeps a journal of what it did. */
public record RollingSweepAllocationManager(
        RollingSweepAllocationStore store,
        RollingSweepAllocationValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RollingSweepAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling sweep allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingSweepAllocationStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        RollingSweepAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling sweep allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingSweepAllocationStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingSweepAllocation item : store.list()) {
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
