package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves filing profiles through their life cycle and keeps a journal of what it did. */
public record FilingProfileWorkflow(
        FilingProfileStore store,
        FilingProfileValidator validator,
        Clock clock,
        List<String> journal,
        FilingProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FilingProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FilingProfileStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        FilingProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FilingProfileStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        FilingProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing profile %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FilingProfile item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
