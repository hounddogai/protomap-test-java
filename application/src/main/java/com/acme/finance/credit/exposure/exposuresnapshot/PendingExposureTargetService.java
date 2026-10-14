package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending exposure targets through their life cycle and keeps a journal of what it did. */
public record PendingExposureTargetService(
        PendingExposureTargetStore store,
        PendingExposureTargetValidator validator,
        Clock clock,
        List<String> journal,
        PendingExposureTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingExposureTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingExposureTargetStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        PendingExposureTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingExposureTargetStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        PendingExposureTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending exposure target %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingExposureTarget item : store.list()) {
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
