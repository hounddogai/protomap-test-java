package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback credit line agreements through their life cycle and keeps a journal of what it did. */
public record FallbackCreditLineAgreementDesk(
        FallbackCreditLineAgreementStore store,
        FallbackCreditLineAgreementValidator validator,
        Clock clock,
        List<String> journal,
        FallbackCreditLineAgreementEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackCreditLineAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback credit line agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackCreditLineAgreementStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        FallbackCreditLineAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback credit line agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackCreditLineAgreementStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackCreditLineAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback credit line agreement %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FallbackCreditLineAgreement item : store.list()) {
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
