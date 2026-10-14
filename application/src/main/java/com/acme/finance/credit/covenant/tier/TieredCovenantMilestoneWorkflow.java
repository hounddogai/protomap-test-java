package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered covenant milestones through their life cycle and keeps a journal of what it did. */
public record TieredCovenantMilestoneWorkflow(
        TieredCovenantMilestoneStore store,
        TieredCovenantMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        TieredCovenantMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TieredCovenantMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered covenant milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredCovenantMilestoneStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        TieredCovenantMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered covenant milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredCovenantMilestoneStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        TieredCovenantMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered covenant milestone %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TieredCovenantMilestone item : store.list()) {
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
