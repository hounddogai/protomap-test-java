package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global cash position drafts through their life cycle and keeps a journal of what it did. */
public record GlobalCashPositionDraftDesk(
        GlobalCashPositionDraftStore store,
        GlobalCashPositionDraftValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        GlobalCashPositionDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global cash position draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalCashPositionDraftStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        GlobalCashPositionDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global cash position draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalCashPositionDraftStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (GlobalCashPositionDraft item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
