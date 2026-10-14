package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling statutory return estimates through their life cycle and keeps a journal of what it did. */
public record RollingStatutoryReturnEstimateService(
        RollingStatutoryReturnEstimateStore store,
        RollingStatutoryReturnEstimateValidator validator,
        Clock clock,
        List<String> journal,
        RollingStatutoryReturnEstimateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingStatutoryReturnEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingStatutoryReturnEstimateStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        RollingStatutoryReturnEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingStatutoryReturnEstimateStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double quote(String code) {
        RollingStatutoryReturnEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling statutory return estimate %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (RollingStatutoryReturnEstimate item : store.list()) {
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
