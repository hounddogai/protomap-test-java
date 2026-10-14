package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling distribution variances through their life cycle and keeps a journal of what it did. */
public record RollingDistributionVarianceService(
        RollingDistributionVarianceStore store,
        RollingDistributionVarianceValidator validator,
        Clock clock,
        List<String> journal,
        RollingDistributionVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RollingDistributionVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling distribution variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingDistributionVarianceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        RollingDistributionVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling distribution variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingDistributionVarianceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        RollingDistributionVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling distribution variance %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RollingDistributionVariance item : store.list()) {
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
