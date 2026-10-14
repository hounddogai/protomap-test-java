package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves scheduled collateral notices through their life cycle and keeps a journal of what it did. */
public record ScheduledCollateralNoticeCoordinator(
        ScheduledCollateralNoticeStore store,
        ScheduledCollateralNoticeValidator validator,
        Clock clock,
        List<String> journal,
        ScheduledCollateralNoticeEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        ScheduledCollateralNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ScheduledCollateralNoticeStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        ScheduledCollateralNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ScheduledCollateralNoticeStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        ScheduledCollateralNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("scheduled collateral notice %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ScheduledCollateralNotice item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
