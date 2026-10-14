package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pool manifests through their life cycle and keeps a journal of what it did. */
public record PoolManifestDesk(
        PoolManifestStore store,
        PoolManifestValidator validator,
        Clock clock,
        List<String> journal,
        PoolManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PoolManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PoolManifestStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        PoolManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PoolManifestStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double score(String code) {
        PoolManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pool manifest %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PoolManifest item : store.list()) {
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
