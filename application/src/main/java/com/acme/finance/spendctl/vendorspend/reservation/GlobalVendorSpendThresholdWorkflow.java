package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global vendor spend thresholds through their life cycle and keeps a journal of what it did. */
public record GlobalVendorSpendThresholdWorkflow(
        GlobalVendorSpendThresholdStore store,
        GlobalVendorSpendThresholdValidator validator,
        Clock clock,
        List<String> journal,
        GlobalVendorSpendThresholdEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        GlobalVendorSpendThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global vendor spend threshold %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalVendorSpendThresholdStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        GlobalVendorSpendThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global vendor spend threshold %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalVendorSpendThresholdStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        GlobalVendorSpendThreshold item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global vendor spend threshold %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (GlobalVendorSpendThreshold item : store.list()) {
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
