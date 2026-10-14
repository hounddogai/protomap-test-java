package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict elimination segments through their life cycle and keeps a journal of what it did. */
public record StrictEliminationSegmentService(
        StrictEliminationSegmentStore store,
        StrictEliminationSegmentValidator validator,
        Clock clock,
        List<String> journal,
        StrictEliminationSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        StrictEliminationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict elimination segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictEliminationSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        StrictEliminationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict elimination segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictEliminationSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        StrictEliminationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict elimination segment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StrictEliminationSegment item : store.list()) {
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
