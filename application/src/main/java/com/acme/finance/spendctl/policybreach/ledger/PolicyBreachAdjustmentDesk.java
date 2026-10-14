package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach adjustments through their life cycle and keeps a journal of what it did. */
public record PolicyBreachAdjustmentDesk(
        PolicyBreachAdjustmentStore store,
        PolicyBreachAdjustmentValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachAdjustmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach adjustment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachAdjustmentStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        PolicyBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach adjustment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachAdjustmentStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        PolicyBreachAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach adjustment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PolicyBreachAdjustment item : store.list()) {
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
