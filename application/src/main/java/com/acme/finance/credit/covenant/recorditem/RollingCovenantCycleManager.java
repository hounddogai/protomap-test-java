package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling covenant cycles through their life cycle and keeps a journal of what it did. */
public record RollingCovenantCycleManager(
        RollingCovenantCycleStore store,
        RollingCovenantCycleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RollingCovenantCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling covenant cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingCovenantCycleStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void close(String code, String reason) {
        RollingCovenantCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling covenant cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingCovenantCycleStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingCovenantCycle item : store.list()) {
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
