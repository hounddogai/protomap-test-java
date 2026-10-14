package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient capital call thresholds through their life cycle and keeps a journal of what it did. */
public record LenientCapitalCallThresholdCoordinator(
        LenientCapitalCallThresholdStore store,
        LenientCapitalCallThresholdValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LenientCapitalCallThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient capital call threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientCapitalCallThresholdStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        LenientCapitalCallThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient capital call threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientCapitalCallThresholdStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (LenientCapitalCallThreshold item : store.list()) {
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
