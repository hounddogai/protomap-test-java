package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback covenant records through their life cycle and keeps a journal of what it did. */
public record FallbackCovenantRecordManager(
        FallbackCovenantRecordStore store,
        FallbackCovenantRecordValidator validator,
        Clock clock,
        List<String> journal,
        FallbackCovenantRecordEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackCovenantRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback covenant record %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackCovenantRecordStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        FallbackCovenantRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback covenant record %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackCovenantRecordStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackCovenantRecord item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback covenant record %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackCovenantRecord item : store.list()) {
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
