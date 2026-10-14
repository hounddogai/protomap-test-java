package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted cash position drafts through their life cycle and keeps a journal of what it did. */
public record WeightedCashPositionDraftDesk(
        WeightedCashPositionDraftStore store,
        WeightedCashPositionDraftValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        WeightedCashPositionDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted cash position draft %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedCashPositionDraftStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        WeightedCashPositionDraft item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted cash position draft %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedCashPositionDraftStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (WeightedCashPositionDraft item : store.list()) {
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
