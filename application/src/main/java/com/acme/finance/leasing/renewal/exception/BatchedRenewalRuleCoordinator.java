package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched renewal rules through their life cycle and keeps a journal of what it did. */
public record BatchedRenewalRuleCoordinator(
        BatchedRenewalRuleStore store,
        BatchedRenewalRuleValidator validator,
        Clock clock,
        List<String> journal,
        BatchedRenewalRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        BatchedRenewalRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched renewal rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedRenewalRuleStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        BatchedRenewalRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched renewal rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedRenewalRuleStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        BatchedRenewalRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched renewal rule %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedRenewalRule item : store.list()) {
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
