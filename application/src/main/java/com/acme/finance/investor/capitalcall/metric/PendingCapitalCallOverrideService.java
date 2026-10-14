package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending capital call overrides through their life cycle and keeps a journal of what it did. */
public record PendingCapitalCallOverrideService(
        PendingCapitalCallOverrideStore store,
        PendingCapitalCallOverrideValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingCapitalCallOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending capital call override %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingCapitalCallOverrideStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        PendingCapitalCallOverride item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending capital call override %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingCapitalCallOverrideStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PendingCapitalCallOverride item : store.list()) {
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
