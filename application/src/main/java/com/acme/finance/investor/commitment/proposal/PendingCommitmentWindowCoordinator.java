package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending commitment windows through their life cycle and keeps a journal of what it did. */
public record PendingCommitmentWindowCoordinator(
        PendingCommitmentWindowStore store,
        PendingCommitmentWindowValidator validator,
        Clock clock,
        List<String> journal,
        PendingCommitmentWindowEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PendingCommitmentWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending commitment window %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingCommitmentWindowStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        PendingCommitmentWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending commitment window %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingCommitmentWindowStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        PendingCommitmentWindow item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending commitment window %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PendingCommitmentWindow item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
