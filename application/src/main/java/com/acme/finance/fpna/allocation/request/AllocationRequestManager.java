package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves allocation requests through their life cycle and keeps a journal of what it did. */
public record AllocationRequestManager(
        AllocationRequestStore store,
        AllocationRequestValidator validator,
        Clock clock,
        List<String> journal,
        AllocationRequestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AllocationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation request %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AllocationRequestStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        AllocationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation request %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AllocationRequestStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        AllocationRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation request %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AllocationRequest item : store.list()) {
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
