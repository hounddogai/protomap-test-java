package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted approval chain claims through their life cycle and keeps a journal of what it did. */
public record WeightedApprovalChainClaimCoordinator(
        WeightedApprovalChainClaimStore store,
        WeightedApprovalChainClaimValidator validator,
        Clock clock,
        List<String> journal,
        WeightedApprovalChainClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        WeightedApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted approval chain claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedApprovalChainClaimStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        WeightedApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted approval chain claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedApprovalChainClaimStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        WeightedApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted approval chain claim %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WeightedApprovalChainClaim item : store.list()) {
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
