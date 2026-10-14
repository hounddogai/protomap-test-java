package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy tax return variances through their life cycle and keeps a journal of what it did. */
public record LegacyTaxReturnVarianceCoordinator(
        LegacyTaxReturnVarianceStore store,
        LegacyTaxReturnVarianceValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        LegacyTaxReturnVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy tax return variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyTaxReturnVarianceStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        LegacyTaxReturnVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy tax return variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyTaxReturnVarianceStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LegacyTaxReturnVariance item : store.list()) {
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
