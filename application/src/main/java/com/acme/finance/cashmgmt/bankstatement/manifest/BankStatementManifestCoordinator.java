package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves bank statement manifests through their life cycle and keeps a journal of what it did. */
public record BankStatementManifestCoordinator(
        BankStatementManifestStore store,
        BankStatementManifestValidator validator,
        Clock clock,
        List<String> journal,
        BankStatementManifestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        BankStatementManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement manifest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BankStatementManifestStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        BankStatementManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement manifest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BankStatementManifestStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        BankStatementManifest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("bank statement manifest %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BankStatementManifest item : store.list()) {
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
