package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves variance manifests through their life cycle and keeps a journal of what it did. */
public record VarianceManifestManager(
        VarianceManifestStore store,
        VarianceManifestValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        VarianceManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VarianceManifestStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void retire(String code, String reason) {
        VarianceManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("variance manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VarianceManifestStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (VarianceManifest item : store.list()) {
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
