package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default vendor spend groups through their life cycle and keeps a journal of what it did. */
public record DefaultVendorSpendGroupDesk(
        DefaultVendorSpendGroupStore store,
        DefaultVendorSpendGroupValidator validator,
        Clock clock,
        List<String> journal,
        DefaultVendorSpendGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultVendorSpendGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultVendorSpendGroupStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        DefaultVendorSpendGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultVendorSpendGroupStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        DefaultVendorSpendGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend group %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (DefaultVendorSpendGroup item : store.list()) {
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
