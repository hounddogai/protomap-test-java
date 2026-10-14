package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling covenant baselines through their life cycle and keeps a journal of what it did. */
public record RollingCovenantBaselineManager(
        RollingCovenantBaselineStore store,
        RollingCovenantBaselineValidator validator,
        Clock clock,
        List<String> journal,
        RollingCovenantBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingCovenantBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling covenant baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingCovenantBaselineStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        RollingCovenantBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling covenant baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingCovenantBaselineStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        RollingCovenantBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling covenant baseline %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingCovenantBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
