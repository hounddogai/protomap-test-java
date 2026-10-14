package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched contract bundles through their life cycle and keeps a journal of what it did. */
public record BatchedContractBundleManager(
        BatchedContractBundleStore store,
        BatchedContractBundleValidator validator,
        Clock clock,
        List<String> journal,
        BatchedContractBundleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        BatchedContractBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched contract bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedContractBundleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        BatchedContractBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched contract bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedContractBundleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        BatchedContractBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched contract bundle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (BatchedContractBundle item : store.list()) {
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
