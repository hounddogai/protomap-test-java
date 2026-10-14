package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default limit breach quotas through their life cycle and keeps a journal of what it did. */
public record DefaultLimitBreachQuotaManager(
        DefaultLimitBreachQuotaStore store,
        DefaultLimitBreachQuotaValidator validator,
        Clock clock,
        List<String> journal,
        DefaultLimitBreachQuotaEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultLimitBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default limit breach quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultLimitBreachQuotaStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void close(String code, String reason) {
        DefaultLimitBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default limit breach quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultLimitBreachQuotaStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        DefaultLimitBreachQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default limit breach quota %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultLimitBreachQuota item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
