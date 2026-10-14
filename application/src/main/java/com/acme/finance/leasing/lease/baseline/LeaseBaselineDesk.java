package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lease baselines through their life cycle and keeps a journal of what it did. */
public record LeaseBaselineDesk(
        LeaseBaselineStore store,
        LeaseBaselineValidator validator,
        Clock clock,
        List<String> journal,
        LeaseBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LeaseBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LeaseBaselineStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        LeaseBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LeaseBaselineStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        LeaseBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease baseline %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (LeaseBaseline item : store.list()) {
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
