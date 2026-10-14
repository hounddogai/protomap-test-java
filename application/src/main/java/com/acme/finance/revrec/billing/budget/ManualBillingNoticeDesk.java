package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual billing notices through their life cycle and keeps a journal of what it did. */
public record ManualBillingNoticeDesk(
        ManualBillingNoticeStore store,
        ManualBillingNoticeValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        ManualBillingNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual billing notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualBillingNoticeStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        ManualBillingNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual billing notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualBillingNoticeStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (ManualBillingNotice item : store.list()) {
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
