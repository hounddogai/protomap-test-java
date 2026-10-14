package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive consolidation targets through their life cycle and keeps a journal of what it did. */
public record AdaptiveConsolidationTargetService(
        AdaptiveConsolidationTargetStore store,
        AdaptiveConsolidationTargetValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveConsolidationTargetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        AdaptiveConsolidationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive consolidation target %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveConsolidationTargetStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        AdaptiveConsolidationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive consolidation target %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveConsolidationTargetStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        AdaptiveConsolidationTarget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive consolidation target %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AdaptiveConsolidationTarget item : store.list()) {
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
