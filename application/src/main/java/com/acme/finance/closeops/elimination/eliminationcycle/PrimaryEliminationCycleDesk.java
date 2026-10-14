package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary elimination cycles through their life cycle and keeps a journal of what it did. */
public record PrimaryEliminationCycleDesk(
        PrimaryEliminationCycleStore store,
        PrimaryEliminationCycleValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryEliminationCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryEliminationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary elimination cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryEliminationCycleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        PrimaryEliminationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary elimination cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryEliminationCycleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryEliminationCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary elimination cycle %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PrimaryEliminationCycle item : store.list()) {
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
