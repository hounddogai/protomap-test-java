package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending capital call drafts through their life cycle and keeps a journal of what it did. */
public record PendingCapitalCallDraftService(
        PendingCapitalCallDraftStore store,
        PendingCapitalCallDraftValidator validator,
        Clock clock,
        List<String> journal,
        PendingCapitalCallDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PendingCapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending capital call draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingCapitalCallDraftStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        PendingCapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending capital call draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingCapitalCallDraftStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        PendingCapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending capital call draft %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingCapitalCallDraft item : store.list()) {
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
