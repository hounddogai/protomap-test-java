package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global period close notices through their life cycle and keeps a journal of what it did. */
public record GlobalPeriodCloseNoticeService(
        GlobalPeriodCloseNoticeStore store,
        GlobalPeriodCloseNoticeValidator validator,
        Clock clock,
        List<String> journal,
        GlobalPeriodCloseNoticeEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        GlobalPeriodCloseNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global period close notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalPeriodCloseNoticeStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        GlobalPeriodCloseNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global period close notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalPeriodCloseNoticeStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        GlobalPeriodCloseNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global period close notice %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (GlobalPeriodCloseNotice item : store.list()) {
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
