package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional capital call estimates through their life cycle and keeps a journal of what it did. */
public record RegionalCapitalCallEstimateService(
        RegionalCapitalCallEstimateStore store,
        RegionalCapitalCallEstimateValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        RegionalCapitalCallEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional capital call estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalCapitalCallEstimateStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void close(String code, String reason) {
        RegionalCapitalCallEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional capital call estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalCapitalCallEstimateStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RegionalCapitalCallEstimate item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
