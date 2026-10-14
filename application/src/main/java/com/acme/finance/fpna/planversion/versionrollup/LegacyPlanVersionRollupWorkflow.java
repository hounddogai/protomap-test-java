package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy plan version rollups through their life cycle and keeps a journal of what it did. */
public record LegacyPlanVersionRollupWorkflow(
        LegacyPlanVersionRollupStore store,
        LegacyPlanVersionRollupValidator validator,
        Clock clock,
        List<String> journal,
        LegacyPlanVersionRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LegacyPlanVersionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy plan version rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyPlanVersionRollupStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        LegacyPlanVersionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy plan version rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyPlanVersionRollupStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        LegacyPlanVersionRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy plan version rollup %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LegacyPlanVersionRollup item : store.list()) {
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
