package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves purchase card mappings through their life cycle and keeps a journal of what it did. */
public record PurchaseCardMappingManager(
        PurchaseCardMappingStore store,
        PurchaseCardMappingValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        PurchaseCardMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("purchase card mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PurchaseCardMappingStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void close(String code, String reason) {
        PurchaseCardMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("purchase card mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PurchaseCardMappingStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (PurchaseCardMapping item : store.list()) {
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
