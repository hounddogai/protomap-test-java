package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched collateral baselines through their life cycle and keeps a journal of what it did. */
public record BatchedCollateralBaselineManager(
        BatchedCollateralBaselineStore store,
        BatchedCollateralBaselineValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedCollateralBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched collateral baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedCollateralBaselineStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        BatchedCollateralBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched collateral baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedCollateralBaselineStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedCollateralBaseline item : store.list()) {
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
