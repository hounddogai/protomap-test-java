package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves exposure rollups through their life cycle and keeps a journal of what it did. */
public record ExposureRollupDesk(
        ExposureRollupStore store,
        ExposureRollupValidator validator,
        Clock clock,
        List<String> journal,
        ExposureRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ExposureRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ExposureRollupStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        ExposureRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ExposureRollupStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        ExposureRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("exposure rollup %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ExposureRollup item : store.list()) {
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
