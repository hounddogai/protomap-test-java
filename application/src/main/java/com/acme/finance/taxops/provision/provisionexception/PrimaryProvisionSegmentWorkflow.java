package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary provision segments through their life cycle and keeps a journal of what it did. */
public record PrimaryProvisionSegmentWorkflow(
        PrimaryProvisionSegmentStore store,
        PrimaryProvisionSegmentValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryProvisionSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PrimaryProvisionSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary provision segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryProvisionSegmentStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        PrimaryProvisionSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary provision segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryProvisionSegmentStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        PrimaryProvisionSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary provision segment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PrimaryProvisionSegment item : store.list()) {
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
