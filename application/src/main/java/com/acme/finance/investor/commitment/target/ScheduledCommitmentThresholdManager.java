package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled commitment thresholds through their life cycle and keeps a journal of what it did. */
public record ScheduledCommitmentThresholdManager(
        ScheduledCommitmentThresholdStore store,
        ScheduledCommitmentThresholdValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledCommitmentThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ScheduledCommitmentThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled commitment threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledCommitmentThresholdStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        ScheduledCommitmentThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled commitment threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledCommitmentThresholdStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        ScheduledCommitmentThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled commitment threshold %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ScheduledCommitmentThreshold item : store.list()) {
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
