package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive performance obligation claims through their life cycle and keeps a journal of what it did. */
public record AdaptivePerformanceObligationClaimManager(
        AdaptivePerformanceObligationClaimStore store,
        AdaptivePerformanceObligationClaimValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AdaptivePerformanceObligationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive performance obligation claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptivePerformanceObligationClaimStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        AdaptivePerformanceObligationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive performance obligation claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptivePerformanceObligationClaimStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptivePerformanceObligationClaim item : store.list()) {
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
