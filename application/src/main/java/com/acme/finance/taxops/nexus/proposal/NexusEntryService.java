package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves nexus entries through their life cycle and keeps a journal of what it did. */
public record NexusEntryService(
        NexusEntryStore store,
        NexusEntryValidator validator,
        Clock clock,
        List<String> journal,
        NexusEntryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        NexusEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nexus entry %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(NexusEntryStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        NexusEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nexus entry %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(NexusEntryStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        NexusEntry item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("nexus entry %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (NexusEntry item : store.list()) {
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
