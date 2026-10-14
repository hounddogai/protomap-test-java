package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves cash position adjustments through their life cycle and keeps a journal of what it did. */
public record CashPositionAdjustmentService(
        CashPositionAdjustmentStore store,
        CashPositionAdjustmentValidator validator,
        Clock clock,
        List<String> journal,
        CashPositionAdjustmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        CashPositionAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position adjustment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CashPositionAdjustmentStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        CashPositionAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position adjustment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CashPositionAdjustmentStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        CashPositionAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position adjustment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (CashPositionAdjustment item : store.list()) {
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
