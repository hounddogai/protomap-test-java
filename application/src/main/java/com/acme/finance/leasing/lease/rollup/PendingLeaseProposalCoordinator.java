package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending lease proposals through their life cycle and keeps a journal of what it did. */
public record PendingLeaseProposalCoordinator(
        PendingLeaseProposalStore store,
        PendingLeaseProposalValidator validator,
        Clock clock,
        List<String> journal,
        PendingLeaseProposalEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingLeaseProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending lease proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingLeaseProposalStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        PendingLeaseProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending lease proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingLeaseProposalStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        PendingLeaseProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending lease proposal %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PendingLeaseProposal item : store.list()) {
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
