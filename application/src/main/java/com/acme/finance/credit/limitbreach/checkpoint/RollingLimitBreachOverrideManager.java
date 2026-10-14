package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling limit breach overrides through their life cycle and keeps a journal of what it did. */
public record RollingLimitBreachOverrideManager(
        RollingLimitBreachOverrideStore store,
        RollingLimitBreachOverrideValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RollingLimitBreachOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling limit breach override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingLimitBreachOverrideStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        RollingLimitBreachOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling limit breach override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingLimitBreachOverrideStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingLimitBreachOverride item : store.list()) {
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
