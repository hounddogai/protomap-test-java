package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive right of use plans through their life cycle and keeps a journal of what it did. */
public record AdaptiveRightOfUsePlanService(
        AdaptiveRightOfUsePlanStore store,
        AdaptiveRightOfUsePlanValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AdaptiveRightOfUsePlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive right of use plan %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveRightOfUsePlanStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        AdaptiveRightOfUsePlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive right of use plan %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveRightOfUsePlanStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (AdaptiveRightOfUsePlan item : store.list()) {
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
