package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal contract allocations through their life cycle and keeps a journal of what it did. */
public record SeasonalContractAllocationManager(
        SeasonalContractAllocationStore store,
        SeasonalContractAllocationValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalContractAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        SeasonalContractAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal contract allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalContractAllocationStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        SeasonalContractAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal contract allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalContractAllocationStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        SeasonalContractAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal contract allocation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SeasonalContractAllocation item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
