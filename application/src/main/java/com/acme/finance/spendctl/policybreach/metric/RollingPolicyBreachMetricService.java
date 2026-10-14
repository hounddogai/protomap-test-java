package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves rolling policy breach metrics through their life cycle and keeps a journal of what it did. */
public record RollingPolicyBreachMetricService(
        RollingPolicyBreachMetricStore store,
        RollingPolicyBreachMetricValidator validator,
        Clock clock,
        List<String> journal,
        RollingPolicyBreachMetricEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RollingPolicyBreachMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling policy breach metric %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RollingPolicyBreachMetricStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        RollingPolicyBreachMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling policy breach metric %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RollingPolicyBreachMetricStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double score(String code) {
        RollingPolicyBreachMetric item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("rolling policy breach metric %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (RollingPolicyBreachMetric item : store.list()) {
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
