package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves contract variances through their life cycle and keeps a journal of what it did. */
public record ContractVarianceWorkflow(
        ContractVarianceStore store,
        ContractVarianceValidator validator,
        Clock clock,
        List<String> journal,
        ContractVarianceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ContractVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract variance %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ContractVarianceStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        ContractVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract variance %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ContractVarianceStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double evaluate(String code) {
        ContractVariance item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract variance %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ContractVariance item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
