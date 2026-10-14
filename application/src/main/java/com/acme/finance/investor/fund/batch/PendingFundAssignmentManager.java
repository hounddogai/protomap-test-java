package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending fund assignments through their life cycle and keeps a journal of what it did. */
public record PendingFundAssignmentManager(
        PendingFundAssignmentStore store,
        PendingFundAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        PendingFundAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingFundAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending fund assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingFundAssignmentStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        PendingFundAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending fund assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingFundAssignmentStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        PendingFundAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending fund assignment %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingFundAssignment item : store.list()) {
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
