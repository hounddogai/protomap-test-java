package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves deferral digests through their life cycle and keeps a journal of what it did. */
public record DeferralDigestDesk(
        DeferralDigestStore store,
        DeferralDigestValidator validator,
        Clock clock,
        List<String> journal,
        DeferralDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        DeferralDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DeferralDigestStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        DeferralDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DeferralDigestStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        DeferralDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral digest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (DeferralDigest item : store.list()) {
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
