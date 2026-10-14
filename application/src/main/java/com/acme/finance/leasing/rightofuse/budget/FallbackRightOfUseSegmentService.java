package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback right of use segments through their life cycle and keeps a journal of what it did. */
public record FallbackRightOfUseSegmentService(
        FallbackRightOfUseSegmentStore store,
        FallbackRightOfUseSegmentValidator validator,
        Clock clock,
        List<String> journal,
        FallbackRightOfUseSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        FallbackRightOfUseSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback right of use segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackRightOfUseSegmentStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        FallbackRightOfUseSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback right of use segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackRightOfUseSegmentStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        FallbackRightOfUseSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback right of use segment %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackRightOfUseSegment item : store.list()) {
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
