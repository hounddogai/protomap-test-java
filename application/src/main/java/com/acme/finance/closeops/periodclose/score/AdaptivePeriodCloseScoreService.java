package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive period close scores through their life cycle and keeps a journal of what it did. */
public record AdaptivePeriodCloseScoreService(
        AdaptivePeriodCloseScoreStore store,
        AdaptivePeriodCloseScoreValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AdaptivePeriodCloseScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive period close score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptivePeriodCloseScoreStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        AdaptivePeriodCloseScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive period close score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptivePeriodCloseScoreStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AdaptivePeriodCloseScore item : store.list()) {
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
