package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves approval chain forecasts through their life cycle and keeps a journal of what it did. */
public record ApprovalChainForecastCoordinator(
        ApprovalChainForecastStore store,
        ApprovalChainForecastValidator validator,
        Clock clock,
        List<String> journal,
        ApprovalChainForecastEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ApprovalChainForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain forecast %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ApprovalChainForecastStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        ApprovalChainForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain forecast %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ApprovalChainForecastStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double score(String code) {
        ApprovalChainForecast item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("approval chain forecast %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ApprovalChainForecast item : store.list()) {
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
