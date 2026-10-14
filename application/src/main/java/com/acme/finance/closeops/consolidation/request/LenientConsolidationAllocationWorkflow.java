package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient consolidation allocations through their life cycle and keeps a journal of what it did. */
public record LenientConsolidationAllocationWorkflow(
        LenientConsolidationAllocationStore store,
        LenientConsolidationAllocationValidator validator,
        Clock clock,
        List<String> journal,
        LenientConsolidationAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LenientConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient consolidation allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientConsolidationAllocationStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        LenientConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient consolidation allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientConsolidationAllocationStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        LenientConsolidationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient consolidation allocation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (LenientConsolidationAllocation item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
