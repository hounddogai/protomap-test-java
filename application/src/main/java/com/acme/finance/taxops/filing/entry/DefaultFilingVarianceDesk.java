package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default filing variances through their life cycle and keeps a journal of what it did. */
public record DefaultFilingVarianceDesk(
        DefaultFilingVarianceStore store,
        DefaultFilingVarianceValidator validator,
        Clock clock,
        List<String> journal,
        DefaultFilingVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        DefaultFilingVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default filing variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultFilingVarianceStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        DefaultFilingVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default filing variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultFilingVarianceStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        DefaultFilingVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default filing variance %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (DefaultFilingVariance item : store.list()) {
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
