package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered performance obligation reviews through their life cycle and keeps a journal of what it did. */
public record TieredPerformanceObligationReviewService(
        TieredPerformanceObligationReviewStore store,
        TieredPerformanceObligationReviewValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TieredPerformanceObligationReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered performance obligation review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredPerformanceObligationReviewStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        TieredPerformanceObligationReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered performance obligation review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredPerformanceObligationReviewStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TieredPerformanceObligationReview item : store.list()) {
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
