package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves performance obligation manifests through their life cycle and keeps a journal of what it did. */
public record PerformanceObligationManifestDesk(
        PerformanceObligationManifestStore store,
        PerformanceObligationManifestValidator validator,
        Clock clock,
        List<String> journal,
        PerformanceObligationManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PerformanceObligationManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PerformanceObligationManifestStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void close(String code, String reason) {
        PerformanceObligationManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PerformanceObligationManifestStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        PerformanceObligationManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("performance obligation manifest %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PerformanceObligationManifest item : store.list()) {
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
