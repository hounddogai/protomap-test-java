package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves consolidation claims through their life cycle and keeps a journal of what it did. */
public record ConsolidationClaimService(
        ConsolidationClaimStore store,
        ConsolidationClaimValidator validator,
        Clock clock,
        List<String> journal,
        ConsolidationClaimEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ConsolidationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("consolidation claim %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ConsolidationClaimStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        ConsolidationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("consolidation claim %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ConsolidationClaimStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        ConsolidationClaim item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("consolidation claim %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ConsolidationClaim item : store.list()) {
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
