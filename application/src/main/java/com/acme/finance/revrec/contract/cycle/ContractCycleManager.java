package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves contract cycles through their life cycle and keeps a journal of what it did. */
public record ContractCycleManager(
        ContractCycleStore store,
        ContractCycleValidator validator,
        Clock clock,
        List<String> journal,
        ContractCycleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract cycle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ContractCycleStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void finish(String code, String reason) {
        ContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract cycle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ContractCycleStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double quote(String code) {
        ContractCycle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract cycle %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ContractCycle item : store.list()) {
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
