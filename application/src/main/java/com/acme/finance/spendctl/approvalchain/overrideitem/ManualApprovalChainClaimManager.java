package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual approval chain claims through their life cycle and keeps a journal of what it did. */
public record ManualApprovalChainClaimManager(
        ManualApprovalChainClaimStore store,
        ManualApprovalChainClaimValidator validator,
        Clock clock,
        List<String> journal,
        ManualApprovalChainClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ManualApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual approval chain claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualApprovalChainClaimStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        ManualApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual approval chain claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualApprovalChainClaimStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        ManualApprovalChainClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual approval chain claim %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualApprovalChainClaim item : store.list()) {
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
