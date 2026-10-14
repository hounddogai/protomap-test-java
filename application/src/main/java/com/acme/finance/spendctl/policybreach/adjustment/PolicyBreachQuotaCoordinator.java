package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach quotas through their life cycle and keeps a journal of what it did. */
public record PolicyBreachQuotaCoordinator(
        PolicyBreachQuotaStore store,
        PolicyBreachQuotaValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PolicyBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachQuotaStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void finish(String code, String reason) {
        PolicyBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachQuotaStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double estimate(String code) {
        PolicyBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach quota %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PolicyBreachQuota item : store.list()) {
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
