package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves policy breach rules through their life cycle and keeps a journal of what it did. */
public record PolicyBreachRuleWorkflow(
        PolicyBreachRuleStore store,
        PolicyBreachRuleValidator validator,
        Clock clock,
        List<String> journal,
        PolicyBreachRuleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        PolicyBreachRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach rule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PolicyBreachRuleStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void finish(String code, String reason) {
        PolicyBreachRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach rule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PolicyBreachRuleStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double estimate(String code) {
        PolicyBreachRule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("policy breach rule %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PolicyBreachRule item : store.list()) {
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
