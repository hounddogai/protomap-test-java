package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax lot scores through their life cycle and keeps a journal of what it did. */
public record TaxLotScoreDesk(
        TaxLotScoreStore store,
        TaxLotScoreValidator validator,
        Clock clock,
        List<String> journal,
        TaxLotScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TaxLotScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxLotScoreStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        TaxLotScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxLotScoreStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double estimate(String code) {
        TaxLotScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot score %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (TaxLotScore item : store.list()) {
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
