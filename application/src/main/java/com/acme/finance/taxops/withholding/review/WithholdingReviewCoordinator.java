package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves withholding reviews through their life cycle and keeps a journal of what it did. */
public record WithholdingReviewCoordinator(
        WithholdingReviewStore store,
        WithholdingReviewValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WithholdingReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WithholdingReviewStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        WithholdingReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("withholding review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WithholdingReviewStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (WithholdingReview item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
