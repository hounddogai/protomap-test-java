package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lease requests through their life cycle and keeps a journal of what it did. */
public record LeaseRequestWorkflow(
        LeaseRequestStore store,
        LeaseRequestValidator validator,
        Clock clock,
        List<String> journal,
        LeaseRequestEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LeaseRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease request %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LeaseRequestStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void close(String code, String reason) {
        LeaseRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease request %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LeaseRequestStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public double score(String code) {
        LeaseRequest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lease request %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LeaseRequest item : store.list()) {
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
