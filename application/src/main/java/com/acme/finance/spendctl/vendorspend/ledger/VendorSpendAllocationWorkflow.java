package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves vendor spend allocations through their life cycle and keeps a journal of what it did. */
public record VendorSpendAllocationWorkflow(
        VendorSpendAllocationStore store,
        VendorSpendAllocationValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        VendorSpendAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend allocation %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VendorSpendAllocationStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        VendorSpendAllocation item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend allocation %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VendorSpendAllocationStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (VendorSpendAllocation item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getExpiresAt() > cutoff) {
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
