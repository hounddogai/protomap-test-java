package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves approval chain targets through their life cycle and keeps a journal of what it did. */
public record ApprovalChainTargetDesk(
        ApprovalChainTargetStore store,
        ApprovalChainTargetValidator validator,
        Clock clock,
        List<String> journal,
        ApprovalChainTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ApprovalChainTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ApprovalChainTargetStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        ApprovalChainTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ApprovalChainTargetStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        ApprovalChainTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain target %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ApprovalChainTarget item : store.list()) {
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
