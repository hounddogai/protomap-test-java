package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return segments through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnSegmentService(
        StatutoryReturnSegmentStore store,
        StatutoryReturnSegmentValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        StatutoryReturnSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        StatutoryReturnSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (StatutoryReturnSegment item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
