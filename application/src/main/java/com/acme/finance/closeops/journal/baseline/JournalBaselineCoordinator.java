package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves journal baselines through their life cycle and keeps a journal of what it did. */
public record JournalBaselineCoordinator(
        JournalBaselineStore store,
        JournalBaselineValidator validator,
        Clock clock,
        List<String> journal,
        JournalBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        JournalBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(JournalBaselineStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        JournalBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(JournalBaselineStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        JournalBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal baseline %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (JournalBaseline item : store.list()) {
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
