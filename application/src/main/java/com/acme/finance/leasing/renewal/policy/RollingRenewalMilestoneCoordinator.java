package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling renewal milestones through their life cycle and keeps a journal of what it did. */
public record RollingRenewalMilestoneCoordinator(
        RollingRenewalMilestoneStore store,
        RollingRenewalMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        RollingRenewalMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RollingRenewalMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling renewal milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingRenewalMilestoneStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        RollingRenewalMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling renewal milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingRenewalMilestoneStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        RollingRenewalMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling renewal milestone %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingRenewalMilestone item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
