package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax lot baselines through their life cycle and keeps a journal of what it did. */
public record TaxLotBaselineManager(
        TaxLotBaselineStore store,
        TaxLotBaselineValidator validator,
        Clock clock,
        List<String> journal,
        TaxLotBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TaxLotBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxLotBaselineStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        TaxLotBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxLotBaselineStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        TaxLotBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax lot baseline %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TaxLotBaseline item : store.list()) {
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
