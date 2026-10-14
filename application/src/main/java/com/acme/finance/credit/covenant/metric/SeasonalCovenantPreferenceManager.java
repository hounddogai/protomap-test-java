package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal covenant preferences through their life cycle and keeps a journal of what it did. */
public record SeasonalCovenantPreferenceManager(
        SeasonalCovenantPreferenceStore store,
        SeasonalCovenantPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalCovenantPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        SeasonalCovenantPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal covenant preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalCovenantPreferenceStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        SeasonalCovenantPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal covenant preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalCovenantPreferenceStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        SeasonalCovenantPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal covenant preference %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (SeasonalCovenantPreference item : store.list()) {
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
