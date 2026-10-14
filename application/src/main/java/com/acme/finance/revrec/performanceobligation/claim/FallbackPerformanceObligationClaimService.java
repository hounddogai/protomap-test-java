package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback performance obligation claims through their life cycle and keeps a journal of what it did. */
public record FallbackPerformanceObligationClaimService(
        FallbackPerformanceObligationClaimStore store,
        FallbackPerformanceObligationClaimValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackPerformanceObligationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback performance obligation claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackPerformanceObligationClaimStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        FallbackPerformanceObligationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback performance obligation claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackPerformanceObligationClaimStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackPerformanceObligationClaim item : store.list()) {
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
