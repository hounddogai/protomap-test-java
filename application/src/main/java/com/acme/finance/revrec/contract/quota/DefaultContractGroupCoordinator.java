package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default contract groups through their life cycle and keeps a journal of what it did. */
public record DefaultContractGroupCoordinator(
        DefaultContractGroupStore store,
        DefaultContractGroupValidator validator,
        Clock clock,
        List<String> journal,
        DefaultContractGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        DefaultContractGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default contract group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultContractGroupStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void retire(String code, String reason) {
        DefaultContractGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default contract group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultContractGroupStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double quote(String code) {
        DefaultContractGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default contract group %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DefaultContractGroup item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getEndsAt() > cutoff) {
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
