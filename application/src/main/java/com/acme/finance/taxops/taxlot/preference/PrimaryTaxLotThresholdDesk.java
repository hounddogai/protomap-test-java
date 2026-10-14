package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary tax lot thresholds through their life cycle and keeps a journal of what it did. */
public record PrimaryTaxLotThresholdDesk(
        PrimaryTaxLotThresholdStore store,
        PrimaryTaxLotThresholdValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryTaxLotThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryTaxLotThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax lot threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryTaxLotThresholdStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        PrimaryTaxLotThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax lot threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryTaxLotThresholdStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryTaxLotThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax lot threshold %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PrimaryTaxLotThreshold item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
