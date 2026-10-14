package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves performance obligation policies through their life cycle and keeps a journal of what it did. */
public record PerformanceObligationPolicyCoordinator(
        PerformanceObligationPolicyStore store,
        PerformanceObligationPolicyValidator validator,
        Clock clock,
        List<String> journal,
        PerformanceObligationPolicyEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PerformanceObligationPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation policy %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PerformanceObligationPolicyStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        PerformanceObligationPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation policy %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PerformanceObligationPolicyStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double evaluate(String code) {
        PerformanceObligationPolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation policy %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PerformanceObligationPolicy item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
