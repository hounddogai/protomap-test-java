package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves plan version milestones through their life cycle and keeps a journal of what it did. */
public record PlanVersionMilestoneManager(
        PlanVersionMilestoneStore store,
        PlanVersionMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        PlanVersionMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PlanVersionMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("plan version milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PlanVersionMilestoneStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        PlanVersionMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("plan version milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PlanVersionMilestoneStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        PlanVersionMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("plan version milestone %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PlanVersionMilestone item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
