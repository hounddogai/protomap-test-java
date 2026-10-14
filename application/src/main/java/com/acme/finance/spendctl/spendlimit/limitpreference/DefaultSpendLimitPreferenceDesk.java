package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default spend limit preferences through their life cycle and keeps a journal of what it did. */
public record DefaultSpendLimitPreferenceDesk(
        DefaultSpendLimitPreferenceStore store,
        DefaultSpendLimitPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        DefaultSpendLimitPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultSpendLimitPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default spend limit preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultSpendLimitPreferenceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        DefaultSpendLimitPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default spend limit preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultSpendLimitPreferenceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        DefaultSpendLimitPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default spend limit preference %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (DefaultSpendLimitPreference item : store.list()) {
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
