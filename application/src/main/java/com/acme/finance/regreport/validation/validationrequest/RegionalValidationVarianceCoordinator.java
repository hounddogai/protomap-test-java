package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional validation variances through their life cycle and keeps a journal of what it did. */
public record RegionalValidationVarianceCoordinator(
        RegionalValidationVarianceStore store,
        RegionalValidationVarianceValidator validator,
        Clock clock,
        List<String> journal,
        RegionalValidationVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RegionalValidationVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional validation variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalValidationVarianceStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        RegionalValidationVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional validation variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalValidationVarianceStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        RegionalValidationVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional validation variance %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RegionalValidationVariance item : store.list()) {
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
