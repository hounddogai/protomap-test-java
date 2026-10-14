package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rating groups through their life cycle and keeps a journal of what it did. */
public record RatingGroupCoordinator(
        RatingGroupStore store,
        RatingGroupValidator validator,
        Clock clock,
        List<String> journal,
        RatingGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RatingGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RatingGroupStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        RatingGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RatingGroupStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        RatingGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rating group %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RatingGroup item : store.list()) {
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
