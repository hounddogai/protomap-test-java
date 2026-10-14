package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves validation variances through their life cycle and keeps a journal of what it did. */
public record ValidationVarianceService(
        ValidationVarianceStore store,
        ValidationVarianceValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ValidationVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ValidationVarianceStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        ValidationVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("validation variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ValidationVarianceStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ValidationVariance item : store.list()) {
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
