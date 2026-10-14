package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary forecast agreements through their life cycle and keeps a journal of what it did. */
public record PrimaryForecastAgreementWorkflow(
        PrimaryForecastAgreementStore store,
        PrimaryForecastAgreementValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryForecastAgreementEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        PrimaryForecastAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary forecast agreement %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryForecastAgreementStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        PrimaryForecastAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary forecast agreement %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryForecastAgreementStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        PrimaryForecastAgreement item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary forecast agreement %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (PrimaryForecastAgreement item : store.list()) {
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
