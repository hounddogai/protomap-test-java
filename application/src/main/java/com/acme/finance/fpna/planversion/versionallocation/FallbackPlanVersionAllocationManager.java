package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback plan version allocations through their life cycle and keeps a journal of what it did. */
public record FallbackPlanVersionAllocationManager(
        FallbackPlanVersionAllocationStore store,
        FallbackPlanVersionAllocationValidator validator,
        Clock clock,
        List<String> journal,
        FallbackPlanVersionAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        FallbackPlanVersionAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback plan version allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackPlanVersionAllocationStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        FallbackPlanVersionAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback plan version allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackPlanVersionAllocationStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        FallbackPlanVersionAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback plan version allocation %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackPlanVersionAllocation item : store.list()) {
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
