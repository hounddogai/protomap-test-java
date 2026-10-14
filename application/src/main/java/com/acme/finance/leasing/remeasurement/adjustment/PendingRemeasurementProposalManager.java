package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending remeasurement proposals through their life cycle and keeps a journal of what it did. */
public record PendingRemeasurementProposalManager(
        PendingRemeasurementProposalStore store,
        PendingRemeasurementProposalValidator validator,
        Clock clock,
        List<String> journal,
        PendingRemeasurementProposalEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingRemeasurementProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending remeasurement proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingRemeasurementProposalStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        PendingRemeasurementProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending remeasurement proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingRemeasurementProposalStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        PendingRemeasurementProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending remeasurement proposal %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingRemeasurementProposal item : store.list()) {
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
