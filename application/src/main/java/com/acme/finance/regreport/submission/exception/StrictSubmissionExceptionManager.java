package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict submission exceptions through their life cycle and keeps a journal of what it did. */
public record StrictSubmissionExceptionManager(
        StrictSubmissionExceptionStore store,
        StrictSubmissionExceptionValidator validator,
        Clock clock,
        List<String> journal,
        StrictSubmissionExceptionEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        StrictSubmissionException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict submission exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictSubmissionExceptionStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        StrictSubmissionException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict submission exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictSubmissionExceptionStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        StrictSubmissionException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict submission exception %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (StrictSubmissionException item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
