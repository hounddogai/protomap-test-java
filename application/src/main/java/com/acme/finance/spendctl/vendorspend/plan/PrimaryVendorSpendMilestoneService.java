package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary vendor spend milestones through their life cycle and keeps a journal of what it did. */
public record PrimaryVendorSpendMilestoneService(
        PrimaryVendorSpendMilestoneStore store,
        PrimaryVendorSpendMilestoneValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PrimaryVendorSpendMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary vendor spend milestone %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryVendorSpendMilestoneStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        PrimaryVendorSpendMilestone item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary vendor spend milestone %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryVendorSpendMilestoneStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (PrimaryVendorSpendMilestone item : store.list()) {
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
