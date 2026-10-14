package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy allocation mappings through their life cycle and keeps a journal of what it did. */
public record LegacyAllocationMappingCoordinator(
        LegacyAllocationMappingStore store,
        LegacyAllocationMappingValidator validator,
        Clock clock,
        List<String> journal,
        LegacyAllocationMappingEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LegacyAllocationMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyAllocationMappingStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        LegacyAllocationMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyAllocationMappingStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        LegacyAllocationMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy allocation mapping %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyAllocationMapping item : store.list()) {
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
