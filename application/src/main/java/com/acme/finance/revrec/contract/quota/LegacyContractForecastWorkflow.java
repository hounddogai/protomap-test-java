package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy contract forecasts through their life cycle and keeps a journal of what it did. */
public record LegacyContractForecastWorkflow(
        LegacyContractForecastStore store,
        LegacyContractForecastValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LegacyContractForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy contract forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyContractForecastStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void close(String code, String reason) {
        LegacyContractForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy contract forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyContractForecastStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LegacyContractForecast item : store.list()) {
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
