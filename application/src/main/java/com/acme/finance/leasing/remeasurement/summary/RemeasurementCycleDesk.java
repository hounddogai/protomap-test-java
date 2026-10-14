package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves remeasurement cycles through their life cycle and keeps a journal of what it did. */
public record RemeasurementCycleDesk(
        RemeasurementCycleStore store,
        RemeasurementCycleValidator validator,
        Clock clock,
        List<String> journal,
        RemeasurementCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RemeasurementCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RemeasurementCycleStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        RemeasurementCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RemeasurementCycleStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        RemeasurementCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("remeasurement cycle %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RemeasurementCycle item : store.list()) {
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
