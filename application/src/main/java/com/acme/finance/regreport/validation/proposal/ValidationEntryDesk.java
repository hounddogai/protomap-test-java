package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves validation entries through their life cycle and keeps a journal of what it did. */
public record ValidationEntryDesk(
        ValidationEntryStore store,
        ValidationEntryValidator validator,
        Clock clock,
        List<String> journal,
        ValidationEntryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ValidationEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation entry %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ValidationEntryStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        ValidationEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation entry %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ValidationEntryStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        ValidationEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation entry %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ValidationEntry item : store.list()) {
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
