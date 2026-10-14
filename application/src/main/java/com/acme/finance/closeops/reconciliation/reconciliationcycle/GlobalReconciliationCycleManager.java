package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global reconciliation cycles through their life cycle and keeps a journal of what it did. */
public record GlobalReconciliationCycleManager(
        GlobalReconciliationCycleStore store,
        GlobalReconciliationCycleValidator validator,
        Clock clock,
        List<String> journal,
        GlobalReconciliationCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalReconciliationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global reconciliation cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalReconciliationCycleStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        GlobalReconciliationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global reconciliation cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalReconciliationCycleStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        GlobalReconciliationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global reconciliation cycle %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (GlobalReconciliationCycle item : store.list()) {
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
