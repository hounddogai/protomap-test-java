package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive journal mappings through their life cycle and keeps a journal of what it did. */
public record AdaptiveJournalMappingCoordinator(
        AdaptiveJournalMappingStore store,
        AdaptiveJournalMappingValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AdaptiveJournalMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive journal mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveJournalMappingStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        AdaptiveJournalMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive journal mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveJournalMappingStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AdaptiveJournalMapping item : store.list()) {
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
