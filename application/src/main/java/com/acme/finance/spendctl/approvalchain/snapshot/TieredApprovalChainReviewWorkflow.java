package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered approval chain reviews through their life cycle and keeps a journal of what it did. */
public record TieredApprovalChainReviewWorkflow(
        TieredApprovalChainReviewStore store,
        TieredApprovalChainReviewValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        TieredApprovalChainReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered approval chain review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredApprovalChainReviewStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        TieredApprovalChainReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered approval chain review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredApprovalChainReviewStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (TieredApprovalChainReview item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
