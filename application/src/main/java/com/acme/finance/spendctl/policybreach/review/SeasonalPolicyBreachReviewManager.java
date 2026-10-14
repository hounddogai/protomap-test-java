package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal policy breach reviews through their life cycle and keeps a journal of what it did. */
public record SeasonalPolicyBreachReviewManager(
        SeasonalPolicyBreachReviewStore store,
        SeasonalPolicyBreachReviewValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalPolicyBreachReviewEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SeasonalPolicyBreachReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal policy breach review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalPolicyBreachReviewStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        SeasonalPolicyBreachReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal policy breach review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalPolicyBreachReviewStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        SeasonalPolicyBreachReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal policy breach review %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SeasonalPolicyBreachReview item : store.list()) {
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
