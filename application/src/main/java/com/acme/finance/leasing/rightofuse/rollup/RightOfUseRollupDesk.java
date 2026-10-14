package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves right of use rollups through their life cycle and keeps a journal of what it did. */
public record RightOfUseRollupDesk(
        RightOfUseRollupStore store,
        RightOfUseRollupValidator validator,
        Clock clock,
        List<String> journal,
        RightOfUseRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RightOfUseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RightOfUseRollupStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        RightOfUseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RightOfUseRollupStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        RightOfUseRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("right of use rollup %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RightOfUseRollup item : store.list()) {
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
