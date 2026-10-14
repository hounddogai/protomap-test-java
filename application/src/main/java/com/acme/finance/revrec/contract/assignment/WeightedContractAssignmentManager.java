package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves weighted contract assignments through their life cycle and keeps a journal of what it did. */
public record WeightedContractAssignmentManager(
        WeightedContractAssignmentStore store,
        WeightedContractAssignmentValidator validator,
        Clock clock,
        List<String> journal,
        WeightedContractAssignmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        WeightedContractAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted contract assignment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(WeightedContractAssignmentStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        WeightedContractAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted contract assignment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(WeightedContractAssignmentStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        WeightedContractAssignment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("weighted contract assignment %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (WeightedContractAssignment item : store.list()) {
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
