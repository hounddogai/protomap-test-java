package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy approval chain segments through their life cycle and keeps a journal of what it did. */
public record LegacyApprovalChainSegmentService(
        LegacyApprovalChainSegmentStore store,
        LegacyApprovalChainSegmentValidator validator,
        Clock clock,
        List<String> journal,
        LegacyApprovalChainSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyApprovalChainSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy approval chain segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyApprovalChainSegmentStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        LegacyApprovalChainSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy approval chain segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyApprovalChainSegmentStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        LegacyApprovalChainSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy approval chain segment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyApprovalChainSegment item : store.list()) {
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
