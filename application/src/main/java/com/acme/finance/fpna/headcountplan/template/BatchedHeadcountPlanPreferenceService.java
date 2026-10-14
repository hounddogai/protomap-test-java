package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched headcount plan preferences through their life cycle and keeps a journal of what it did. */
public record BatchedHeadcountPlanPreferenceService(
        BatchedHeadcountPlanPreferenceStore store,
        BatchedHeadcountPlanPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        BatchedHeadcountPlanPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BatchedHeadcountPlanPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedHeadcountPlanPreferenceStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        BatchedHeadcountPlanPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedHeadcountPlanPreferenceStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedHeadcountPlanPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched headcount plan preference %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedHeadcountPlanPreference item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
