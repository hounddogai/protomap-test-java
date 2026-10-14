package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves capped nav groups through their life cycle and keeps a journal of what it did. */
public record CappedNavGroupDesk(
        CappedNavGroupStore store,
        CappedNavGroupValidator validator,
        Clock clock,
        List<String> journal,
        CappedNavGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        CappedNavGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped nav group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(CappedNavGroupStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        CappedNavGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped nav group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(CappedNavGroupStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double estimate(String code) {
        CappedNavGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("capped nav group %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (CappedNavGroup item : store.list()) {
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
