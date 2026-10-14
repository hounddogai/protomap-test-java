package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax return adjustments through their life cycle and keeps a journal of what it did. */
public record TaxReturnAdjustmentDesk(
        TaxReturnAdjustmentStore store,
        TaxReturnAdjustmentValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        TaxReturnAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return adjustment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxReturnAdjustmentStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        TaxReturnAdjustment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return adjustment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxReturnAdjustmentStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TaxReturnAdjustment item : store.list()) {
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
