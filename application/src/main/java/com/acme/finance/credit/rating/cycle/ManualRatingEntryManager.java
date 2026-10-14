package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual rating entries through their life cycle and keeps a journal of what it did. */
public record ManualRatingEntryManager(
        ManualRatingEntryStore store,
        ManualRatingEntryValidator validator,
        Clock clock,
        List<String> journal,
        ManualRatingEntryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ManualRatingEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual rating entry %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualRatingEntryStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        ManualRatingEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual rating entry %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualRatingEntryStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        ManualRatingEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual rating entry %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ManualRatingEntry item : store.list()) {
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
