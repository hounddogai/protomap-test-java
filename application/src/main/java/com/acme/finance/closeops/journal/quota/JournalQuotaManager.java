package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves journal quotas through their life cycle and keeps a journal of what it did. */
public record JournalQuotaManager(
        JournalQuotaStore store,
        JournalQuotaValidator validator,
        Clock clock,
        List<String> journal,
        JournalQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        JournalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(JournalQuotaStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        JournalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(JournalQuotaStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        JournalQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("journal quota %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (JournalQuota item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
