package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional filing estimates through their life cycle and keeps a journal of what it did. */
public record RegionalFilingEstimateCoordinator(
        RegionalFilingEstimateStore store,
        RegionalFilingEstimateValidator validator,
        Clock clock,
        List<String> journal,
        RegionalFilingEstimateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RegionalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalFilingEstimateStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void close(String code, String reason) {
        RegionalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalFilingEstimateStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        RegionalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional filing estimate %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RegionalFilingEstimate item : store.list()) {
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
