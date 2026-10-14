package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves limit breach adjustments through their life cycle and keeps a journal of what it did. */
public record LimitBreachAdjustmentService(
        LimitBreachAdjustmentStore store,
        LimitBreachAdjustmentValidator validator,
        Clock clock,
        List<String> journal,
        LimitBreachAdjustmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LimitBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach adjustment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LimitBreachAdjustmentStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        LimitBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach adjustment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LimitBreachAdjustmentStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        LimitBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach adjustment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LimitBreachAdjustment item : store.list()) {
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
