package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted accrual scores through their life cycle and keeps a journal of what it did. */
public record WeightedAccrualScoreCoordinator(
        WeightedAccrualScoreStore store,
        WeightedAccrualScoreValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        WeightedAccrualScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted accrual score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedAccrualScoreStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        WeightedAccrualScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted accrual score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedAccrualScoreStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WeightedAccrualScore item : store.list()) {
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
