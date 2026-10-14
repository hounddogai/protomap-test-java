package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capital call drafts through their life cycle and keeps a journal of what it did. */
public record CapitalCallDraftManager(
        CapitalCallDraftStore store,
        CapitalCallDraftValidator validator,
        Clock clock,
        List<String> journal,
        CapitalCallDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CapitalCallDraftStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        CapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CapitalCallDraftStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        CapitalCallDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capital call draft %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (CapitalCallDraft item : store.list()) {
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
