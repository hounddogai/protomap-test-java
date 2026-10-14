package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capital call exceptions through their life cycle and keeps a journal of what it did. */
public record CapitalCallExceptionDesk(
        CapitalCallExceptionStore store,
        CapitalCallExceptionValidator validator,
        Clock clock,
        List<String> journal,
        CapitalCallExceptionEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CapitalCallException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CapitalCallExceptionStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        CapitalCallException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CapitalCallExceptionStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        CapitalCallException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call exception %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CapitalCallException item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
