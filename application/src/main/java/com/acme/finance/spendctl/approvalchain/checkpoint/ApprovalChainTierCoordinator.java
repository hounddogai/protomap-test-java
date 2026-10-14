package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves approval chain tiers through their life cycle and keeps a journal of what it did. */
public record ApprovalChainTierCoordinator(
        ApprovalChainTierStore store,
        ApprovalChainTierValidator validator,
        Clock clock,
        List<String> journal,
        ApprovalChainTierEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ApprovalChainTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ApprovalChainTierStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        ApprovalChainTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ApprovalChainTierStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        ApprovalChainTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain tier %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ApprovalChainTier item : store.list()) {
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
