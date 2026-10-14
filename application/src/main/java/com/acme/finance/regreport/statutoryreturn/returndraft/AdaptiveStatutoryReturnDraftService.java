package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive statutory return drafts through their life cycle and keeps a journal of what it did. */
public record AdaptiveStatutoryReturnDraftService(
        AdaptiveStatutoryReturnDraftStore store,
        AdaptiveStatutoryReturnDraftValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveStatutoryReturnDraftEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AdaptiveStatutoryReturnDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive statutory return draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveStatutoryReturnDraftStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        AdaptiveStatutoryReturnDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive statutory return draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveStatutoryReturnDraftStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        AdaptiveStatutoryReturnDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive statutory return draft %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptiveStatutoryReturnDraft item : store.list()) {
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
