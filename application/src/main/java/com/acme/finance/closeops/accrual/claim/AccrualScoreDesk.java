package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves accrual scores through their life cycle and keeps a journal of what it did. */
public record AccrualScoreDesk(
        AccrualScoreStore store,
        AccrualScoreValidator validator,
        Clock clock,
        List<String> journal,
        AccrualScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AccrualScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AccrualScoreStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        AccrualScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AccrualScoreStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        AccrualScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("accrual score %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AccrualScore item : store.list()) {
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
