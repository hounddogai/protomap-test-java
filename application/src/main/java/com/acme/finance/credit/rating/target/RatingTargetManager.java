package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rating targets through their life cycle and keeps a journal of what it did. */
public record RatingTargetManager(
        RatingTargetStore store,
        RatingTargetValidator validator,
        Clock clock,
        List<String> journal,
        RatingTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RatingTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RatingTargetStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void settle(String code, String reason) {
        RatingTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RatingTargetStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        RatingTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating target %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RatingTarget item : store.list()) {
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
