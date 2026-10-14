package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled approval chain overrides through their life cycle and keeps a journal of what it did. */
public record ScheduledApprovalChainOverrideWorkflow(
        ScheduledApprovalChainOverrideStore store,
        ScheduledApprovalChainOverrideValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledApprovalChainOverrideEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledApprovalChainOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled approval chain override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledApprovalChainOverrideStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        ScheduledApprovalChainOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled approval chain override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledApprovalChainOverrideStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        ScheduledApprovalChainOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled approval chain override %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ScheduledApprovalChainOverride item : store.list()) {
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
