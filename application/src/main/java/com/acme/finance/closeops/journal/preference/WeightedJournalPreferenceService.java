package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted journal preferences through their life cycle and keeps a journal of what it did. */
public record WeightedJournalPreferenceService(
        WeightedJournalPreferenceStore store,
        WeightedJournalPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        WeightedJournalPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        WeightedJournalPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted journal preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedJournalPreferenceStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        WeightedJournalPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted journal preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedJournalPreferenceStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        WeightedJournalPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted journal preference %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (WeightedJournalPreference item : store.list()) {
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
