package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary vendor spend rollups through their life cycle and keeps a journal of what it did. */
public record PrimaryVendorSpendRollupWorkflow(
        PrimaryVendorSpendRollupStore store,
        PrimaryVendorSpendRollupValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryVendorSpendRollupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryVendorSpendRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary vendor spend rollup %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryVendorSpendRollupStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        PrimaryVendorSpendRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary vendor spend rollup %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryVendorSpendRollupStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryVendorSpendRollup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary vendor spend rollup %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PrimaryVendorSpendRollup item : store.list()) {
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
