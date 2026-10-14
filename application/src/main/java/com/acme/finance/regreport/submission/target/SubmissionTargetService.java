package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission targets through their life cycle and keeps a journal of what it did. */
public record SubmissionTargetService(
        SubmissionTargetStore store,
        SubmissionTargetValidator validator,
        Clock clock,
        List<String> journal,
        SubmissionTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SubmissionTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionTargetStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        SubmissionTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionTargetStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        SubmissionTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission target %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (SubmissionTarget item : store.list()) {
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
