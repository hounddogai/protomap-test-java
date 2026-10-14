package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient approval chain slots through their life cycle and keeps a journal of what it did. */
public record LenientApprovalChainSlotService(
        LenientApprovalChainSlotStore store,
        LenientApprovalChainSlotValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        LenientApprovalChainSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient approval chain slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientApprovalChainSlotStatus.PENDING);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is pending", code));
    }

    public void settle(String code, String reason) {
        LenientApprovalChainSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient approval chain slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientApprovalChainSlotStatus.CLOSED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is closed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (LenientApprovalChainSlot item : store.list()) {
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
