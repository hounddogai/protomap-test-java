package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves nav mappings through their life cycle and keeps a journal of what it did. */
public record NavMappingWorkflow(
        NavMappingStore store,
        NavMappingValidator validator,
        Clock clock,
        List<String> journal,
        NavMappingEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        NavMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nav mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(NavMappingStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        NavMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nav mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(NavMappingStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        NavMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nav mapping %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (NavMapping item : store.list()) {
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
