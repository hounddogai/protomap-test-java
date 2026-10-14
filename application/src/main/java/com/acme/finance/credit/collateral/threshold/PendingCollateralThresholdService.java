package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending collateral thresholds through their life cycle and keeps a journal of what it did. */
public record PendingCollateralThresholdService(
        PendingCollateralThresholdStore store,
        PendingCollateralThresholdValidator validator,
        Clock clock,
        List<String> journal,
        PendingCollateralThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingCollateralThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending collateral threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingCollateralThresholdStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        PendingCollateralThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending collateral threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingCollateralThresholdStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        PendingCollateralThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending collateral threshold %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PendingCollateralThreshold item : store.list()) {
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
