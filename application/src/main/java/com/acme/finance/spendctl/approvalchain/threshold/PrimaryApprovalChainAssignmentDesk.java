package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary approval chain assignments through their life cycle and keeps a journal of what it did. */
public record PrimaryApprovalChainAssignmentDesk(
        PrimaryApprovalChainAssignmentStore store,
        PrimaryApprovalChainAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryApprovalChainAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryApprovalChainAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary approval chain assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryApprovalChainAssignmentStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        PrimaryApprovalChainAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary approval chain assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryApprovalChainAssignmentStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryApprovalChainAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary approval chain assignment %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PrimaryApprovalChainAssignment item : store.list()) {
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
