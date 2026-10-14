package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback distribution manifests through their life cycle and keeps a journal of what it did. */
public record FallbackDistributionManifestWorkflow(
        FallbackDistributionManifestStore store,
        FallbackDistributionManifestValidator validator,
        Clock clock,
        List<String> journal,
        FallbackDistributionManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        FallbackDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback distribution manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackDistributionManifestStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        FallbackDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback distribution manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackDistributionManifestStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        FallbackDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback distribution manifest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (FallbackDistributionManifest item : store.list()) {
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
