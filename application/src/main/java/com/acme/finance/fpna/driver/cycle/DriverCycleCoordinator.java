package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves driver cycles through their life cycle and keeps a journal of what it did. */
public record DriverCycleCoordinator(
        DriverCycleStore store,
        DriverCycleValidator validator,
        Clock clock,
        List<String> journal,
        DriverCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        DriverCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DriverCycleStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        DriverCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DriverCycleStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        DriverCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("driver cycle %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (DriverCycle item : store.list()) {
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
