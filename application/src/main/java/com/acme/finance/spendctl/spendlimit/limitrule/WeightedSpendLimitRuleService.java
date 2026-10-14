package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted spend limit rules through their life cycle and keeps a journal of what it did. */
public record WeightedSpendLimitRuleService(
        WeightedSpendLimitRuleStore store,
        WeightedSpendLimitRuleValidator validator,
        Clock clock,
        List<String> journal,
        WeightedSpendLimitRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        WeightedSpendLimitRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted spend limit rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedSpendLimitRuleStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void retire(String code, String reason) {
        WeightedSpendLimitRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted spend limit rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedSpendLimitRuleStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        WeightedSpendLimitRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted spend limit rule %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (WeightedSpendLimitRule item : store.list()) {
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
