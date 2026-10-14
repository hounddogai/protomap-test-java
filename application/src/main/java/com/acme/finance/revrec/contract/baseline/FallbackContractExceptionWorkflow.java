package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves fallback contract exceptions through their life cycle and keeps a journal of what it did. */
public record FallbackContractExceptionWorkflow(
        FallbackContractExceptionStore store,
        FallbackContractExceptionValidator validator,
        Clock clock,
        List<String> journal,
        FallbackContractExceptionEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        FallbackContractException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback contract exception %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(FallbackContractExceptionStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        FallbackContractException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback contract exception %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(FallbackContractExceptionStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        FallbackContractException item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("fallback contract exception %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (FallbackContractException item : store.list()) {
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
