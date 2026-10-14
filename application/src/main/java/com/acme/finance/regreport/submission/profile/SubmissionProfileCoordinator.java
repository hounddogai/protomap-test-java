package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves submission profiles through their life cycle and keeps a journal of what it did. */
public record SubmissionProfileCoordinator(
        SubmissionProfileStore store,
        SubmissionProfileValidator validator,
        Clock clock,
        List<String> journal,
        SubmissionProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        SubmissionProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SubmissionProfileStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        SubmissionProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SubmissionProfileStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        SubmissionProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("submission profile %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SubmissionProfile item : store.list()) {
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
