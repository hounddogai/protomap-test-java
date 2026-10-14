package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach milestones through their life cycle and keeps a journal of what it did. */
public record PolicyBreachMilestoneDesk(
        PolicyBreachMilestoneStore store,
        PolicyBreachMilestoneValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachMilestoneEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachMilestoneStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void complete(String code, String reason) {
        PolicyBreachMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachMilestoneStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        PolicyBreachMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach milestone %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PolicyBreachMilestone item : store.list()) {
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
