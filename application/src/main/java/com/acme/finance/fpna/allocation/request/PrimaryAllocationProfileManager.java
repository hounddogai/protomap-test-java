package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary allocation profiles through their life cycle and keeps a journal of what it did. */
public record PrimaryAllocationProfileManager(
        PrimaryAllocationProfileStore store,
        PrimaryAllocationProfileValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryAllocationProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary allocation profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryAllocationProfileStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        PrimaryAllocationProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary allocation profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryAllocationProfileStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PrimaryAllocationProfile item : store.list()) {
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
