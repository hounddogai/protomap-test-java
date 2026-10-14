package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched right of use tiers through their life cycle and keeps a journal of what it did. */
public record BatchedRightOfUseTierManager(
        BatchedRightOfUseTierStore store,
        BatchedRightOfUseTierValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedRightOfUseTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched right of use tier %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedRightOfUseTierStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        BatchedRightOfUseTier item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched right of use tier %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedRightOfUseTierStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedRightOfUseTier item : store.list()) {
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
