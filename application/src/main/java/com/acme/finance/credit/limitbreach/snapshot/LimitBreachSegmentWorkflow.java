package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves limit breach segments through their life cycle and keeps a journal of what it did. */
public record LimitBreachSegmentWorkflow(
        LimitBreachSegmentStore store,
        LimitBreachSegmentValidator validator,
        Clock clock,
        List<String> journal,
        LimitBreachSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LimitBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LimitBreachSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        LimitBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LimitBreachSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        LimitBreachSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("limit breach segment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LimitBreachSegment item : store.list()) {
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
