package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return profiles through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnProfileDesk(
        StatutoryReturnProfileStore store,
        StatutoryReturnProfileValidator validator,
        Clock clock,
        List<String> journal,
        StatutoryReturnProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        StatutoryReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnProfileStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        StatutoryReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnProfileStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        StatutoryReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return profile %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (StatutoryReturnProfile item : store.list()) {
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
