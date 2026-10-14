package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling vendor spend baselines through their life cycle and keeps a journal of what it did. */
public record RollingVendorSpendBaselineWorkflow(
        RollingVendorSpendBaselineStore store,
        RollingVendorSpendBaselineValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingVendorSpendBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling vendor spend baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingVendorSpendBaselineStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        RollingVendorSpendBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling vendor spend baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingVendorSpendBaselineStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingVendorSpendBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
