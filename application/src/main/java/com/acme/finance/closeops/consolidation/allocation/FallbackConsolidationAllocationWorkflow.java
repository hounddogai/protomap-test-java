package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback consolidation allocations through their life cycle and keeps a journal of what it did. */
public record FallbackConsolidationAllocationWorkflow(
        FallbackConsolidationAllocationStore store,
        FallbackConsolidationAllocationValidator validator,
        Clock clock,
        List<String> journal,
        FallbackConsolidationAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        FallbackConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackConsolidationAllocationStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        FallbackConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackConsolidationAllocationStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback consolidation allocation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackConsolidationAllocation item : store.list()) {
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
