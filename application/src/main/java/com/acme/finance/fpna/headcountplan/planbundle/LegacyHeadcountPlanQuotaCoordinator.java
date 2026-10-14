package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves legacy headcount plan quotas through their life cycle and keeps a journal of what it did. */
public record LegacyHeadcountPlanQuotaCoordinator(
        LegacyHeadcountPlanQuotaStore store,
        LegacyHeadcountPlanQuotaValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LegacyHeadcountPlanQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy headcount plan quota %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LegacyHeadcountPlanQuotaStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        LegacyHeadcountPlanQuota item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("legacy headcount plan quota %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LegacyHeadcountPlanQuotaStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LegacyHeadcountPlanQuota item : store.list()) {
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
