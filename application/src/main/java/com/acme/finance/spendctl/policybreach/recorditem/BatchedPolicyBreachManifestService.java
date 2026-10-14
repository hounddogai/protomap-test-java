package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched policy breach manifests through their life cycle and keeps a journal of what it did. */
public record BatchedPolicyBreachManifestService(
        BatchedPolicyBreachManifestStore store,
        BatchedPolicyBreachManifestValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BatchedPolicyBreachManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched policy breach manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedPolicyBreachManifestStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void retire(String code, String reason) {
        BatchedPolicyBreachManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched policy breach manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedPolicyBreachManifestStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (BatchedPolicyBreachManifest item : store.list()) {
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
