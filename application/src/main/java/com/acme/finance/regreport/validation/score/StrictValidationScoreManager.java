package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves strict validation scores through their life cycle and keeps a journal of what it did. */
public record StrictValidationScoreManager(
        StrictValidationScoreStore store,
        StrictValidationScoreValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        StrictValidationScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict validation score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StrictValidationScoreStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        StrictValidationScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("strict validation score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StrictValidationScoreStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StrictValidationScore item : store.list()) {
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
