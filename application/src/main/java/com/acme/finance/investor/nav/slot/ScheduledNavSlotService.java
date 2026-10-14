package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled nav slots through their life cycle and keeps a journal of what it did. */
public record ScheduledNavSlotService(
        ScheduledNavSlotStore store,
        ScheduledNavSlotValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledNavSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled nav slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledNavSlotStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void close(String code, String reason) {
        ScheduledNavSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled nav slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledNavSlotStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ScheduledNavSlot item : store.list()) {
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
