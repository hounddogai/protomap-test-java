package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves forecast summaries through their life cycle and keeps a journal of what it did. */
public record ForecastSummaryWorkflow(
        ForecastSummaryStore store,
        ForecastSummaryValidator validator,
        Clock clock,
        List<String> journal,
        ForecastSummaryEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ForecastSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast summary %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ForecastSummaryStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        ForecastSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast summary %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ForecastSummaryStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        ForecastSummary item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast summary %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ForecastSummary item : store.list()) {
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
