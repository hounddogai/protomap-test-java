package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending contract scores through their life cycle and keeps a journal of what it did. */
public record PendingContractScoreManager(
        PendingContractScoreStore store,
        PendingContractScoreValidator validator,
        Clock clock,
        List<String> journal,
        PendingContractScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PendingContractScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending contract score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingContractScoreStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        PendingContractScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending contract score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingContractScoreStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        PendingContractScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending contract score %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PendingContractScore item : store.list()) {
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
