package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient distribution manifests through their life cycle and keeps a journal of what it did. */
public record LenientDistributionManifestService(
        LenientDistributionManifestStore store,
        LenientDistributionManifestValidator validator,
        Clock clock,
        List<String> journal,
        LenientDistributionManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LenientDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient distribution manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientDistributionManifestStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        LenientDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient distribution manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientDistributionManifestStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        LenientDistributionManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient distribution manifest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (LenientDistributionManifest item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
