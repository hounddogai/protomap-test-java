package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered statutory return snapshots through their life cycle and keeps a journal of what it did. */
public record TieredStatutoryReturnSnapshotDesk(
        TieredStatutoryReturnSnapshotStore store,
        TieredStatutoryReturnSnapshotValidator validator,
        Clock clock,
        List<String> journal,
        TieredStatutoryReturnSnapshotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        TieredStatutoryReturnSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered statutory return snapshot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredStatutoryReturnSnapshotStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        TieredStatutoryReturnSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered statutory return snapshot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredStatutoryReturnSnapshotStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        TieredStatutoryReturnSnapshot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered statutory return snapshot %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TieredStatutoryReturnSnapshot item : store.list()) {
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
