package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves deferral groups through their life cycle and keeps a journal of what it did. */
public record DeferralGroupDesk(
        DeferralGroupStore store,
        DeferralGroupValidator validator,
        Clock clock,
        List<String> journal,
        DeferralGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        DeferralGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DeferralGroupStatus.WARMING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is warming", code));
    }

    public void complete(String code, String reason) {
        DeferralGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DeferralGroupStatus.STOPPED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is stopped: %s", code, reason));
    }

    public double score(String code) {
        DeferralGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("deferral group %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (DeferralGroup item : store.list()) {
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
