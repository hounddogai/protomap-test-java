package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pool snapshots through their life cycle and keeps a journal of what it did. */
public record PoolSnapshotManager(
        PoolSnapshotStore store,
        PoolSnapshotValidator validator,
        Clock clock,
        List<String> journal,
        PoolSnapshotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PoolSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool snapshot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PoolSnapshotStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        PoolSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool snapshot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PoolSnapshotStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        PoolSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool snapshot %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PoolSnapshot item : store.list()) {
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
