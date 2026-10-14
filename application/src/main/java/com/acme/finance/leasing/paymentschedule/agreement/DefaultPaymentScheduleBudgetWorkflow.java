package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default payment schedule budgets through their life cycle and keeps a journal of what it did. */
public record DefaultPaymentScheduleBudgetWorkflow(
        DefaultPaymentScheduleBudgetStore store,
        DefaultPaymentScheduleBudgetValidator validator,
        Clock clock,
        List<String> journal,
        DefaultPaymentScheduleBudgetEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DefaultPaymentScheduleBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default payment schedule budget %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultPaymentScheduleBudgetStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        DefaultPaymentScheduleBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default payment schedule budget %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultPaymentScheduleBudgetStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultPaymentScheduleBudget item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default payment schedule budget %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultPaymentScheduleBudget item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getCreatedAt() > cutoff) {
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
