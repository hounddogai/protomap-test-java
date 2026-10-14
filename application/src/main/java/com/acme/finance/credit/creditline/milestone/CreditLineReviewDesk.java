package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line reviews through their life cycle and keeps a journal of what it did. */
public record CreditLineReviewDesk(
        CreditLineReviewStore store,
        CreditLineReviewValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineReviewEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CreditLineReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line review %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineReviewStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        CreditLineReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line review %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineReviewStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        CreditLineReview item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line review %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (CreditLineReview item : store.list()) {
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
