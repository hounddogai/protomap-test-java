package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal filing estimates through their life cycle and keeps a journal of what it did. */
public record SeasonalFilingEstimateManager(
        SeasonalFilingEstimateStore store,
        SeasonalFilingEstimateValidator validator,
        Clock clock,
        List<String> journal,
        SeasonalFilingEstimateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        SeasonalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal filing estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalFilingEstimateStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        SeasonalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal filing estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalFilingEstimateStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        SeasonalFilingEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal filing estimate %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (SeasonalFilingEstimate item : store.list()) {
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
