package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled collateral scores through their life cycle and keeps a journal of what it did. */
public record ScheduledCollateralScoreService(
        ScheduledCollateralScoreStore store,
        ScheduledCollateralScoreValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledCollateralScoreEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ScheduledCollateralScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral score %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledCollateralScoreStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        ScheduledCollateralScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral score %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledCollateralScoreStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        ScheduledCollateralScore item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral score %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ScheduledCollateralScore item : store.list()) {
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
