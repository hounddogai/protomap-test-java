package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default vendor spend plans through their life cycle and keeps a journal of what it did. */
public record DefaultVendorSpendPlanService(
        DefaultVendorSpendPlanStore store,
        DefaultVendorSpendPlanValidator validator,
        Clock clock,
        List<String> journal,
        DefaultVendorSpendPlanEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultVendorSpendPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend plan %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultVendorSpendPlanStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        DefaultVendorSpendPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend plan %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultVendorSpendPlanStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double evaluate(String code) {
        DefaultVendorSpendPlan item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default vendor spend plan %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultVendorSpendPlan item : store.list()) {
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
