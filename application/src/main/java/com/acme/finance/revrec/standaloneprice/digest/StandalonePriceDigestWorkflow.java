package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves standalone price digests through their life cycle and keeps a journal of what it did. */
public record StandalonePriceDigestWorkflow(
        StandalonePriceDigestStore store,
        StandalonePriceDigestValidator validator,
        Clock clock,
        List<String> journal,
        StandalonePriceDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        StandalonePriceDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StandalonePriceDigestStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        StandalonePriceDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StandalonePriceDigestStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        StandalonePriceDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price digest %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StandalonePriceDigest item : store.list()) {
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
