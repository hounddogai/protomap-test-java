package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves contract segments through their life cycle and keeps a journal of what it did. */
public record ContractSegmentCoordinator(
        ContractSegmentStore store,
        ContractSegmentValidator validator,
        Clock clock,
        List<String> journal,
        ContractSegmentEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ContractSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract segment %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ContractSegmentStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        ContractSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract segment %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ContractSegmentStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double estimate(String code) {
        ContractSegment item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract segment %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (ContractSegment item : store.list()) {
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
