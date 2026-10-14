package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves remeasurement claims through their life cycle and keeps a journal of what it did. */
public record RemeasurementClaimDesk(
        RemeasurementClaimStore store,
        RemeasurementClaimValidator validator,
        Clock clock,
        List<String> journal,
        RemeasurementClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RemeasurementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RemeasurementClaimStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        RemeasurementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RemeasurementClaimStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        RemeasurementClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement claim %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RemeasurementClaim item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
