package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves period close drafts through their life cycle and keeps a journal of what it did. */
public record PeriodCloseDraftService(
        PeriodCloseDraftStore store,
        PeriodCloseDraftValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PeriodCloseDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PeriodCloseDraftStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        PeriodCloseDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("period close draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PeriodCloseDraftStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PeriodCloseDraft item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
