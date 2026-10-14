package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual limit breach groups through their life cycle and keeps a journal of what it did. */
public record ManualLimitBreachGroupWorkflow(
        ManualLimitBreachGroupStore store,
        ManualLimitBreachGroupValidator validator,
        Clock clock,
        List<String> journal,
        ManualLimitBreachGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        ManualLimitBreachGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual limit breach group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualLimitBreachGroupStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void complete(String code, String reason) {
        ManualLimitBreachGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual limit breach group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualLimitBreachGroupStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double evaluate(String code) {
        ManualLimitBreachGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual limit breach group %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualLimitBreachGroup item : store.list()) {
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
