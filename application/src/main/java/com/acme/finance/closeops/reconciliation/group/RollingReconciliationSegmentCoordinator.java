package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling reconciliation segments through their life cycle and keeps a journal of what it did. */
public record RollingReconciliationSegmentCoordinator(
        RollingReconciliationSegmentStore store,
        RollingReconciliationSegmentValidator validator,
        Clock clock,
        List<String> journal,
        RollingReconciliationSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RollingReconciliationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling reconciliation segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingReconciliationSegmentStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        RollingReconciliationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling reconciliation segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingReconciliationSegmentStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        RollingReconciliationSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling reconciliation segment %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingReconciliationSegment item : store.list()) {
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
