package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves vendor spend summaries through their life cycle and keeps a journal of what it did. */
public record VendorSpendSummaryWorkflow(
        VendorSpendSummaryStore store,
        VendorSpendSummaryValidator validator,
        Clock clock,
        List<String> journal,
        VendorSpendSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        VendorSpendSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VendorSpendSummaryStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void complete(String code, String reason) {
        VendorSpendSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VendorSpendSummaryStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double evaluate(String code) {
        VendorSpendSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend summary %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (VendorSpendSummary item : store.list()) {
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
