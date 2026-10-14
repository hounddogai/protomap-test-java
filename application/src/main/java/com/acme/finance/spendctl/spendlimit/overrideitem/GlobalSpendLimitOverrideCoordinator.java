package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global spend limit overrides through their life cycle and keeps a journal of what it did. */
public record GlobalSpendLimitOverrideCoordinator(
        GlobalSpendLimitOverrideStore store,
        GlobalSpendLimitOverrideValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalSpendLimitOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global spend limit override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalSpendLimitOverrideStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        GlobalSpendLimitOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global spend limit override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalSpendLimitOverrideStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalSpendLimitOverride item : store.list()) {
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
