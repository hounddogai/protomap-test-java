package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary standalone price scores through their life cycle and keeps a journal of what it did. */
public record PrimaryStandalonePriceScoreWorkflow(
        PrimaryStandalonePriceScoreStore store,
        PrimaryStandalonePriceScoreValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryStandalonePriceScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PrimaryStandalonePriceScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary standalone price score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryStandalonePriceScoreStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        PrimaryStandalonePriceScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary standalone price score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryStandalonePriceScoreStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryStandalonePriceScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary standalone price score %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PrimaryStandalonePriceScore item : store.list()) {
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
