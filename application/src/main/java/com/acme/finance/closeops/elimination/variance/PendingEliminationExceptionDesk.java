package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending elimination exceptions through their life cycle and keeps a journal of what it did. */
public record PendingEliminationExceptionDesk(
        PendingEliminationExceptionStore store,
        PendingEliminationExceptionValidator validator,
        Clock clock,
        List<String> journal,
        PendingEliminationExceptionEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingEliminationException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending elimination exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingEliminationExceptionStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void complete(String code, String reason) {
        PendingEliminationException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending elimination exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingEliminationExceptionStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        PendingEliminationException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending elimination exception %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PendingEliminationException item : store.list()) {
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
