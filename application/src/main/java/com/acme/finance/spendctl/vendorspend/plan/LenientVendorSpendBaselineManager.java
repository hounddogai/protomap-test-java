package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient vendor spend baselines through their life cycle and keeps a journal of what it did. */
public record LenientVendorSpendBaselineManager(
        LenientVendorSpendBaselineStore store,
        LenientVendorSpendBaselineValidator validator,
        Clock clock,
        List<String> journal,
        LenientVendorSpendBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LenientVendorSpendBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient vendor spend baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientVendorSpendBaselineStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        LenientVendorSpendBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient vendor spend baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientVendorSpendBaselineStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        LenientVendorSpendBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient vendor spend baseline %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LenientVendorSpendBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
