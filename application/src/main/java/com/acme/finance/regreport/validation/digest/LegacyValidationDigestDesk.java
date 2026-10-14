package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy validation digests through their life cycle and keeps a journal of what it did. */
public record LegacyValidationDigestDesk(
        LegacyValidationDigestStore store,
        LegacyValidationDigestValidator validator,
        Clock clock,
        List<String> journal,
        LegacyValidationDigestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        LegacyValidationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy validation digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyValidationDigestStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        LegacyValidationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy validation digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyValidationDigestStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        LegacyValidationDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy validation digest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LegacyValidationDigest item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
