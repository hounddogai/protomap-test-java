package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary tax return profiles through their life cycle and keeps a journal of what it did. */
public record PrimaryTaxReturnProfileService(
        PrimaryTaxReturnProfileStore store,
        PrimaryTaxReturnProfileValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryTaxReturnProfileEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PrimaryTaxReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax return profile %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryTaxReturnProfileStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void complete(String code, String reason) {
        PrimaryTaxReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax return profile %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryTaxReturnProfileStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        PrimaryTaxReturnProfile item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary tax return profile %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PrimaryTaxReturnProfile item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
