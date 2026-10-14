package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves standalone price audits through their life cycle and keeps a journal of what it did. */
public record StandalonePriceAuditManager(
        StandalonePriceAuditStore store,
        StandalonePriceAuditValidator validator,
        Clock clock,
        List<String> journal,
        StandalonePriceAuditEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        StandalonePriceAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price audit %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StandalonePriceAuditStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        StandalonePriceAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price audit %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StandalonePriceAuditStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        StandalonePriceAudit item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("standalone price audit %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (StandalonePriceAudit item : store.list()) {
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
