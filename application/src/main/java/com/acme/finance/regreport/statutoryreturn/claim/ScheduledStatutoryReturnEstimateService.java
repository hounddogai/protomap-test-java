package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled statutory return estimates through their life cycle and keeps a journal of what it did. */
public record ScheduledStatutoryReturnEstimateService(
        ScheduledStatutoryReturnEstimateStore store,
        ScheduledStatutoryReturnEstimateValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ScheduledStatutoryReturnEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled statutory return estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledStatutoryReturnEstimateStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        ScheduledStatutoryReturnEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled statutory return estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledStatutoryReturnEstimateStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledStatutoryReturnEstimate item : store.list()) {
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
