package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves allocation groups through their life cycle and keeps a journal of what it did. */
public record AllocationGroupDesk(
        AllocationGroupStore store,
        AllocationGroupValidator validator,
        Clock clock,
        List<String> journal,
        AllocationGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AllocationGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AllocationGroupStatus.SCHEDULED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is scheduled", code));
    }

    public void retire(String code, String reason) {
        AllocationGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AllocationGroupStatus.CANCELLED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is cancelled: %s", code, reason));
    }

    public double evaluate(String code) {
        AllocationGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("allocation group %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (AllocationGroup item : store.list()) {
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
