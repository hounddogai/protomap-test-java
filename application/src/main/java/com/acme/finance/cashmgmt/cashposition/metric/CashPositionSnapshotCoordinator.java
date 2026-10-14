package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves cash position snapshots through their life cycle and keeps a journal of what it did. */
public record CashPositionSnapshotCoordinator(
        CashPositionSnapshotStore store,
        CashPositionSnapshotValidator validator,
        Clock clock,
        List<String> journal,
        CashPositionSnapshotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CashPositionSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position snapshot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CashPositionSnapshotStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        CashPositionSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position snapshot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CashPositionSnapshotStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        CashPositionSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("cash position snapshot %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (CashPositionSnapshot item : store.list()) {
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
