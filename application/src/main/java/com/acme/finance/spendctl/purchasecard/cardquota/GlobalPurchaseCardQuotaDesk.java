package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves global purchase card quotas through their life cycle and keeps a journal of what it did. */
public record GlobalPurchaseCardQuotaDesk(
        GlobalPurchaseCardQuotaStore store,
        GlobalPurchaseCardQuotaValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        GlobalPurchaseCardQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global purchase card quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(GlobalPurchaseCardQuotaStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void close(String code, String reason) {
        GlobalPurchaseCardQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("global purchase card quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(GlobalPurchaseCardQuotaStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (GlobalPurchaseCardQuota item : store.list()) {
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
