package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close rollups through their life cycle and keeps a journal of what it did. */
public record PeriodCloseRollupService(
        PeriodCloseRollupStore store,
        PeriodCloseRollupValidator validator,
        Clock clock,
        List<String> journal,
        PeriodCloseRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PeriodCloseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseRollupStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        PeriodCloseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseRollupStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        PeriodCloseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close rollup %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PeriodCloseRollup item : store.list()) {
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
