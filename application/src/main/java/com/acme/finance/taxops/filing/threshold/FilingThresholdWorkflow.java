package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves filing thresholds through their life cycle and keeps a journal of what it did. */
public record FilingThresholdWorkflow(
        FilingThresholdStore store,
        FilingThresholdValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        FilingThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FilingThresholdStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        FilingThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("filing threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FilingThresholdStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FilingThreshold item : store.list()) {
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
