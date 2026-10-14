package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach segments through their life cycle and keeps a journal of what it did. */
public record PolicyBreachSegmentService(
        PolicyBreachSegmentStore store,
        PolicyBreachSegmentValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachSegmentStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        PolicyBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachSegmentStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        PolicyBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach segment %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PolicyBreachSegment item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
