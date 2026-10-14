package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional filing baselines through their life cycle and keeps a journal of what it did. */
public record RegionalFilingBaselineManager(
        RegionalFilingBaselineStore store,
        RegionalFilingBaselineValidator validator,
        Clock clock,
        List<String> journal,
        RegionalFilingBaselineEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        RegionalFilingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing baseline %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalFilingBaselineStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        RegionalFilingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing baseline %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalFilingBaselineStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        RegionalFilingBaseline item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing baseline %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RegionalFilingBaseline item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
