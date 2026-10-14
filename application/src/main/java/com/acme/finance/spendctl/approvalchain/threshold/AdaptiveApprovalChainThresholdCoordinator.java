package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive approval chain thresholds through their life cycle and keeps a journal of what it did. */
public record AdaptiveApprovalChainThresholdCoordinator(
        AdaptiveApprovalChainThresholdStore store,
        AdaptiveApprovalChainThresholdValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AdaptiveApprovalChainThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive approval chain threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveApprovalChainThresholdStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        AdaptiveApprovalChainThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive approval chain threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveApprovalChainThresholdStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (AdaptiveApprovalChainThreshold item : store.list()) {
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
