package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional billing estimates through their life cycle and keeps a journal of what it did. */
public record RegionalBillingEstimateWorkflow(
        RegionalBillingEstimateStore store,
        RegionalBillingEstimateValidator validator,
        Clock clock,
        List<String> journal,
        RegionalBillingEstimateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RegionalBillingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional billing estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalBillingEstimateStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        RegionalBillingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional billing estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalBillingEstimateStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        RegionalBillingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional billing estimate %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RegionalBillingEstimate item : store.list()) {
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
