package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves statutory return slots through their life cycle and keeps a journal of what it did. */
public record StatutoryReturnSlotManager(
        StatutoryReturnSlotStore store,
        StatutoryReturnSlotValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        StatutoryReturnSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(StatutoryReturnSlotStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        StatutoryReturnSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("statutory return slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(StatutoryReturnSlotStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (StatutoryReturnSlot item : store.list()) {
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
