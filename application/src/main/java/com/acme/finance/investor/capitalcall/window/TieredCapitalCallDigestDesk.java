package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered capital call digests through their life cycle and keeps a journal of what it did. */
public record TieredCapitalCallDigestDesk(
        TieredCapitalCallDigestStore store,
        TieredCapitalCallDigestValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TieredCapitalCallDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered capital call digest %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredCapitalCallDigestStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        TieredCapitalCallDigest item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered capital call digest %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredCapitalCallDigestStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TieredCapitalCallDigest item : store.list()) {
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
