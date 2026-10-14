package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient allocation estimates through their life cycle and keeps a journal of what it did. */
public record LenientAllocationEstimateWorkflow(
        LenientAllocationEstimateStore store,
        LenientAllocationEstimateValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LenientAllocationEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient allocation estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientAllocationEstimateStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        LenientAllocationEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient allocation estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientAllocationEstimateStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LenientAllocationEstimate item : store.list()) {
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
