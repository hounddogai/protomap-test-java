package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered amortization claims through their life cycle and keeps a journal of what it did. */
public record TieredAmortizationClaimCoordinator(
        TieredAmortizationClaimStore store,
        TieredAmortizationClaimValidator validator,
        Clock clock,
        List<String> journal,
        TieredAmortizationClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TieredAmortizationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered amortization claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredAmortizationClaimStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        TieredAmortizationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered amortization claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredAmortizationClaimStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        TieredAmortizationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered amortization claim %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TieredAmortizationClaim item : store.list()) {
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
