package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled accrual digests through their life cycle and keeps a journal of what it did. */
public record ScheduledAccrualDigestManager(
        ScheduledAccrualDigestStore store,
        ScheduledAccrualDigestValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledAccrualDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledAccrualDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled accrual digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledAccrualDigestStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        ScheduledAccrualDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled accrual digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledAccrualDigestStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        ScheduledAccrualDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled accrual digest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ScheduledAccrualDigest item : store.list()) {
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
