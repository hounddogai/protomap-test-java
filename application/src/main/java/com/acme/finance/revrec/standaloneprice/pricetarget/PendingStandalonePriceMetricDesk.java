package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending standalone price metrics through their life cycle and keeps a journal of what it did. */
public record PendingStandalonePriceMetricDesk(
        PendingStandalonePriceMetricStore store,
        PendingStandalonePriceMetricValidator validator,
        Clock clock,
        List<String> journal,
        PendingStandalonePriceMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingStandalonePriceMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending standalone price metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingStandalonePriceMetricStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        PendingStandalonePriceMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending standalone price metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingStandalonePriceMetricStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        PendingStandalonePriceMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending standalone price metric %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PendingStandalonePriceMetric item : store.list()) {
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
