package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling vendor spend variances through their life cycle and keeps a journal of what it did. */
public record RollingVendorSpendVarianceCoordinator(
        RollingVendorSpendVarianceStore store,
        RollingVendorSpendVarianceValidator validator,
        Clock clock,
        List<String> journal,
        RollingVendorSpendVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        RollingVendorSpendVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling vendor spend variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingVendorSpendVarianceStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        RollingVendorSpendVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling vendor spend variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingVendorSpendVarianceStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        RollingVendorSpendVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling vendor spend variance %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RollingVendorSpendVariance item : store.list()) {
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
