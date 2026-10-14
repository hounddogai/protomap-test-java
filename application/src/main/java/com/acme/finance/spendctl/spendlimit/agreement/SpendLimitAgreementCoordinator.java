package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves spend limit agreements through their life cycle and keeps a journal of what it did. */
public record SpendLimitAgreementCoordinator(
        SpendLimitAgreementStore store,
        SpendLimitAgreementValidator validator,
        Clock clock,
        List<String> journal,
        SpendLimitAgreementEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SpendLimitAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SpendLimitAgreementStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        SpendLimitAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SpendLimitAgreementStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        SpendLimitAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("spend limit agreement %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (SpendLimitAgreement item : store.list()) {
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
