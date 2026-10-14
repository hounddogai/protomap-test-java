package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves journal targets through their life cycle and keeps a journal of what it did. */
public record JournalTargetManager(
        JournalTargetStore store,
        JournalTargetValidator validator,
        Clock clock,
        List<String> journal,
        JournalTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        JournalTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(JournalTargetStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        JournalTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(JournalTargetStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        JournalTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal target %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (JournalTarget item : store.list()) {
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
