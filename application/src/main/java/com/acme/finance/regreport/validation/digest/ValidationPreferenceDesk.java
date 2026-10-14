package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves validation preferences through their life cycle and keeps a journal of what it did. */
public record ValidationPreferenceDesk(
        ValidationPreferenceStore store,
        ValidationPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        ValidationPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ValidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ValidationPreferenceStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        ValidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ValidationPreferenceStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        ValidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation preference %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ValidationPreference item : store.list()) {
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
