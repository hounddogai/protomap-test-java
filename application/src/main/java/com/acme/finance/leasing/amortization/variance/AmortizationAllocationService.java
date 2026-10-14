package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves amortization allocations through their life cycle and keeps a journal of what it did. */
public record AmortizationAllocationService(
        AmortizationAllocationStore store,
        AmortizationAllocationValidator validator,
        Clock clock,
        List<String> journal,
        AmortizationAllocationEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        AmortizationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AmortizationAllocationStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void complete(String code, String reason) {
        AmortizationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AmortizationAllocationStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        AmortizationAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization allocation %s not found", code));
        }
        double result = engine.compute(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AmortizationAllocation item : store.list()) {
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
