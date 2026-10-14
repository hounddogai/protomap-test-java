package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered withholding reviews through their life cycle and keeps a journal of what it did. */
public record TieredWithholdingReviewManager(
        TieredWithholdingReviewStore store,
        TieredWithholdingReviewValidator validator,
        Clock clock,
        List<String> journal,
        TieredWithholdingReviewEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        TieredWithholdingReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered withholding review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredWithholdingReviewStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        TieredWithholdingReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered withholding review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredWithholdingReviewStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        TieredWithholdingReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered withholding review %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TieredWithholdingReview item : store.list()) {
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
