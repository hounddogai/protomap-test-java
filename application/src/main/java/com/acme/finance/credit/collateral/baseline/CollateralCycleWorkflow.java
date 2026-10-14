package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves collateral cycles through their life cycle and keeps a journal of what it did. */
public record CollateralCycleWorkflow(
        CollateralCycleStore store,
        CollateralCycleValidator validator,
        Clock clock,
        List<String> journal,
        CollateralCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        CollateralCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CollateralCycleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        CollateralCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CollateralCycleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        CollateralCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral cycle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (CollateralCycle item : store.list()) {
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
