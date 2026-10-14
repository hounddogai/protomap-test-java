package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback withholding digests through their life cycle and keeps a journal of what it did. */
public record FallbackWithholdingDigestManager(
        FallbackWithholdingDigestStore store,
        FallbackWithholdingDigestValidator validator,
        Clock clock,
        List<String> journal,
        FallbackWithholdingDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackWithholdingDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackWithholdingDigestStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        FallbackWithholdingDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackWithholdingDigestStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double quote(String code) {
        FallbackWithholdingDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback withholding digest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (FallbackWithholdingDigest item : store.list()) {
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
