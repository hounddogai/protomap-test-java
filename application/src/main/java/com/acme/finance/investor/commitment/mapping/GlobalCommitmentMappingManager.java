package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global commitment mappings through their life cycle and keeps a journal of what it did. */
public record GlobalCommitmentMappingManager(
        GlobalCommitmentMappingStore store,
        GlobalCommitmentMappingValidator validator,
        Clock clock,
        List<String> journal,
        GlobalCommitmentMappingEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        GlobalCommitmentMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global commitment mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalCommitmentMappingStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        GlobalCommitmentMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global commitment mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalCommitmentMappingStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        GlobalCommitmentMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global commitment mapping %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (GlobalCommitmentMapping item : store.list()) {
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
