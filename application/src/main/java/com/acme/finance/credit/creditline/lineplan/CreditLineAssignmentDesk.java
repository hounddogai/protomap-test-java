package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves credit line assignments through their life cycle and keeps a journal of what it did. */
public record CreditLineAssignmentDesk(
        CreditLineAssignmentStore store,
        CreditLineAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        CreditLineAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CreditLineAssignmentStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        CreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CreditLineAssignmentStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        CreditLineAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("credit line assignment %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (CreditLineAssignment item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
