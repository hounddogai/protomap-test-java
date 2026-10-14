package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default distribution overrides through their life cycle and keeps a journal of what it did. */
public record DefaultDistributionOverrideManager(
        DefaultDistributionOverrideStore store,
        DefaultDistributionOverrideValidator validator,
        Clock clock,
        List<String> journal,
        DefaultDistributionOverrideEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultDistributionOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default distribution override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultDistributionOverrideStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        DefaultDistributionOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default distribution override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultDistributionOverrideStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        DefaultDistributionOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default distribution override %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultDistributionOverride item : store.list()) {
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
