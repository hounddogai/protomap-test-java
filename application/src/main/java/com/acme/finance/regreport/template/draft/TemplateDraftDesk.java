package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves template drafts through their life cycle and keeps a journal of what it did. */
public record TemplateDraftDesk(
        TemplateDraftStore store,
        TemplateDraftValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TemplateDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TemplateDraftStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void retire(String code, String reason) {
        TemplateDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("template draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TemplateDraftStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TemplateDraft item : store.list()) {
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
