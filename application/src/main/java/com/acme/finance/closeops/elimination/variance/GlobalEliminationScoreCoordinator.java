package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global elimination scores through their life cycle and keeps a journal of what it did. */
public record GlobalEliminationScoreCoordinator(
        GlobalEliminationScoreStore store,
        GlobalEliminationScoreValidator validator,
        Clock clock,
        List<String> journal,
        GlobalEliminationScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        GlobalEliminationScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global elimination score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalEliminationScoreStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        GlobalEliminationScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global elimination score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalEliminationScoreStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        GlobalEliminationScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global elimination score %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalEliminationScore item : store.list()) {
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
