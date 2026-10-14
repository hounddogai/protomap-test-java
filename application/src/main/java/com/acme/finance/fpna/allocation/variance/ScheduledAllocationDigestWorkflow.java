package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled allocation digests through their life cycle and keeps a journal of what it did. */
public record ScheduledAllocationDigestWorkflow(
        ScheduledAllocationDigestStore store,
        ScheduledAllocationDigestValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledAllocationDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ScheduledAllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled allocation digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledAllocationDigestStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        ScheduledAllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled allocation digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledAllocationDigestStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        ScheduledAllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled allocation digest %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduledAllocationDigest item : store.list()) {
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
