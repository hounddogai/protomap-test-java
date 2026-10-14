package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global plan version preferences through their life cycle and keeps a journal of what it did. */
public record GlobalPlanVersionPreferenceWorkflow(
        GlobalPlanVersionPreferenceStore store,
        GlobalPlanVersionPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        GlobalPlanVersionPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        GlobalPlanVersionPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global plan version preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalPlanVersionPreferenceStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        GlobalPlanVersionPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global plan version preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalPlanVersionPreferenceStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        GlobalPlanVersionPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global plan version preference %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalPlanVersionPreference item : store.list()) {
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
