package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary receipt manifests through their life cycle and keeps a journal of what it did. */
public record PrimaryReceiptManifestDesk(
        PrimaryReceiptManifestStore store,
        PrimaryReceiptManifestValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryReceiptManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PrimaryReceiptManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary receipt manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryReceiptManifestStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        PrimaryReceiptManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary receipt manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryReceiptManifestStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double evaluate(String code) {
        PrimaryReceiptManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary receipt manifest %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PrimaryReceiptManifest item : store.list()) {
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
