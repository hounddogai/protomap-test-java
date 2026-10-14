package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched nexus profiles through their life cycle and keeps a journal of what it did. */
public record BatchedNexusProfileService(
        BatchedNexusProfileStore store,
        BatchedNexusProfileValidator validator,
        Clock clock,
        List<String> journal,
        BatchedNexusProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        BatchedNexusProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched nexus profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedNexusProfileStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        BatchedNexusProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched nexus profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedNexusProfileStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedNexusProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched nexus profile %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (BatchedNexusProfile item : store.list()) {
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
