package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves vendor spend mappings through their life cycle and keeps a journal of what it did. */
public record VendorSpendMappingWorkflow(
        VendorSpendMappingStore store,
        VendorSpendMappingValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        VendorSpendMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(VendorSpendMappingStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void finish(String code, String reason) {
        VendorSpendMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("vendor spend mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(VendorSpendMappingStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (VendorSpendMapping item : store.list()) {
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
