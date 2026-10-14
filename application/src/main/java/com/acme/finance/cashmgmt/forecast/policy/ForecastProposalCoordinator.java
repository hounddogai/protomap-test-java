package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves forecast proposals through their life cycle and keeps a journal of what it did. */
public record ForecastProposalCoordinator(
        ForecastProposalStore store,
        ForecastProposalValidator validator,
        Clock clock,
        List<String> journal,
        ForecastProposalEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ForecastProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ForecastProposalStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void retire(String code, String reason) {
        ForecastProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ForecastProposalStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double estimate(String code) {
        ForecastProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("forecast proposal %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ForecastProposal item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
