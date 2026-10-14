package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves billing thresholds through their life cycle and keeps a journal of what it did. */
public record BillingThresholdDesk(
        BillingThresholdStore store,
        BillingThresholdValidator validator,
        Clock clock,
        List<String> journal,
        BillingThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BillingThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BillingThresholdStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        BillingThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BillingThresholdStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        BillingThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("billing threshold %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BillingThreshold item : store.list()) {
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
