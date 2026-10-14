package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves renewal variances through their life cycle and keeps a journal of what it did. */
public record RenewalVarianceCoordinator(
        RenewalVarianceStore store,
        RenewalVarianceValidator validator,
        Clock clock,
        List<String> journal,
        RenewalVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RenewalVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RenewalVarianceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        RenewalVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RenewalVarianceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        RenewalVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("renewal variance %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RenewalVariance item : store.list()) {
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
