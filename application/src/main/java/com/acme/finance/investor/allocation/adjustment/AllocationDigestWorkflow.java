package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves allocation digests through their life cycle and keeps a journal of what it did. */
public record AllocationDigestWorkflow(
        AllocationDigestStore store,
        AllocationDigestValidator validator,
        Clock clock,
        List<String> journal,
        AllocationDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AllocationDigestStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        AllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AllocationDigestStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        AllocationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation digest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AllocationDigest item : store.list()) {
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
