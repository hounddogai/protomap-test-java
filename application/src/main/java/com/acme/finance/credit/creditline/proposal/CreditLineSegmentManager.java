package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line segments through their life cycle and keeps a journal of what it did. */
public record CreditLineSegmentManager(
        CreditLineSegmentStore store,
        CreditLineSegmentValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        CreditLineSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        CreditLineSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        CreditLineSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line segment %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CreditLineSegment item : store.list()) {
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
