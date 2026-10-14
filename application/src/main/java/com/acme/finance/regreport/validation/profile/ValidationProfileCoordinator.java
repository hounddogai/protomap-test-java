package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves validation profiles through their life cycle and keeps a journal of what it did. */
public record ValidationProfileCoordinator(
        ValidationProfileStore store,
        ValidationProfileValidator validator,
        Clock clock,
        List<String> journal,
        ValidationProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ValidationProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ValidationProfileStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        ValidationProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ValidationProfileStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        ValidationProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation profile %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ValidationProfile item : store.list()) {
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
