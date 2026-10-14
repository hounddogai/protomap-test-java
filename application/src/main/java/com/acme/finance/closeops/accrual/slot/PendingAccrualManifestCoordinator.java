package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves pending accrual manifests through their life cycle and keeps a journal of what it did. */
public record PendingAccrualManifestCoordinator(
        PendingAccrualManifestStore store,
        PendingAccrualManifestValidator validator,
        Clock clock,
        List<String> journal,
        PendingAccrualManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PendingAccrualManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending accrual manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PendingAccrualManifestStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        PendingAccrualManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending accrual manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PendingAccrualManifestStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        PendingAccrualManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("pending accrual manifest %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PendingAccrualManifest item : store.list()) {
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
