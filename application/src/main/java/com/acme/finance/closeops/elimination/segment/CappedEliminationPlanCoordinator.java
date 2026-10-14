package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped elimination plans through their life cycle and keeps a journal of what it did. */
public record CappedEliminationPlanCoordinator(
        CappedEliminationPlanStore store,
        CappedEliminationPlanValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        CappedEliminationPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped elimination plan %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedEliminationPlanStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        CappedEliminationPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped elimination plan %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedEliminationPlanStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CappedEliminationPlan item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
