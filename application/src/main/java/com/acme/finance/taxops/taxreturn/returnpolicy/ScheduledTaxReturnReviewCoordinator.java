package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled tax return reviews through their life cycle and keeps a journal of what it did. */
public record ScheduledTaxReturnReviewCoordinator(
        ScheduledTaxReturnReviewStore store,
        ScheduledTaxReturnReviewValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledTaxReturnReviewEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ScheduledTaxReturnReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledTaxReturnReviewStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        ScheduledTaxReturnReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledTaxReturnReviewStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        ScheduledTaxReturnReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled tax return review %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ScheduledTaxReturnReview item : store.list()) {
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
