package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending nexus manifests through their life cycle and keeps a journal of what it did. */
public record PendingNexusManifestCoordinator(
        PendingNexusManifestStore store,
        PendingNexusManifestValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PendingNexusManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending nexus manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingNexusManifestStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void settle(String code, String reason) {
        PendingNexusManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending nexus manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingNexusManifestStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PendingNexusManifest item : store.list()) {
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
