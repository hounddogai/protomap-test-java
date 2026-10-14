package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback purchase card snapshots through their life cycle and keeps a journal of what it did. */
public record FallbackPurchaseCardSnapshotManager(
        FallbackPurchaseCardSnapshotStore store,
        FallbackPurchaseCardSnapshotValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackPurchaseCardSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback purchase card snapshot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackPurchaseCardSnapshotStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        FallbackPurchaseCardSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback purchase card snapshot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackPurchaseCardSnapshotStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackPurchaseCardSnapshot item : store.list()) {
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
