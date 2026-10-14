package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves covenant rollups through their life cycle and keeps a journal of what it did. */
public record CovenantRollupDesk(
        CovenantRollupStore store,
        CovenantRollupValidator validator,
        Clock clock,
        List<String> journal,
        CovenantRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        CovenantRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("covenant rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CovenantRollupStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        CovenantRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("covenant rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CovenantRollupStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        CovenantRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("covenant rollup %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (CovenantRollup item : store.list()) {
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
