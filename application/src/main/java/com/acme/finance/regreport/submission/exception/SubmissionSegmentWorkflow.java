package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission segments through their life cycle and keeps a journal of what it did. */
public record SubmissionSegmentWorkflow(
        SubmissionSegmentStore store,
        SubmissionSegmentValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SubmissionSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        SubmissionSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SubmissionSegment item : store.list()) {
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
