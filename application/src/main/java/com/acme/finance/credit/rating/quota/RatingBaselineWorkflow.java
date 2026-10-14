package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rating baselines through their life cycle and keeps a journal of what it did. */
public record RatingBaselineWorkflow(
        RatingBaselineStore store,
        RatingBaselineValidator validator,
        Clock clock,
        List<String> journal,
        RatingBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RatingBaselineStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        RatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RatingBaselineStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        RatingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating baseline %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RatingBaseline item : store.list()) {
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
