package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves journal bundles through their life cycle and keeps a journal of what it did. */
public record JournalBundleCoordinator(
        JournalBundleStore store,
        JournalBundleValidator validator,
        Clock clock,
        List<String> journal,
        JournalBundleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        JournalBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(JournalBundleStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        JournalBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(JournalBundleStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        JournalBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal bundle %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (JournalBundle item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
