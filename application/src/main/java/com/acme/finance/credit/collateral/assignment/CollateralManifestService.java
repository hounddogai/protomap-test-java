package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves collateral manifests through their life cycle and keeps a journal of what it did. */
public record CollateralManifestService(
        CollateralManifestStore store,
        CollateralManifestValidator validator,
        Clock clock,
        List<String> journal,
        CollateralManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CollateralManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CollateralManifestStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void settle(String code, String reason) {
        CollateralManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CollateralManifestStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double score(String code) {
        CollateralManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("collateral manifest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (CollateralManifest item : store.list()) {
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
