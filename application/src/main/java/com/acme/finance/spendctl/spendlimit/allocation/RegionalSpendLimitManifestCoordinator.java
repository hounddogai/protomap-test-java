package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional spend limit manifests through their life cycle and keeps a journal of what it did. */
public record RegionalSpendLimitManifestCoordinator(
        RegionalSpendLimitManifestStore store,
        RegionalSpendLimitManifestValidator validator,
        Clock clock,
        List<String> journal,
        RegionalSpendLimitManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RegionalSpendLimitManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional spend limit manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalSpendLimitManifestStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        RegionalSpendLimitManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional spend limit manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalSpendLimitManifestStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        RegionalSpendLimitManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional spend limit manifest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (RegionalSpendLimitManifest item : store.list()) {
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
