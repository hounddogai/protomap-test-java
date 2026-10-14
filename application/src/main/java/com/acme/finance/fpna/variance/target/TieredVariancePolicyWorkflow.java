package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered variance policies through their life cycle and keeps a journal of what it did. */
public record TieredVariancePolicyWorkflow(
        TieredVariancePolicyStore store,
        TieredVariancePolicyValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        TieredVariancePolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered variance policy %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredVariancePolicyStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        TieredVariancePolicy item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered variance policy %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredVariancePolicyStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (TieredVariancePolicy item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
