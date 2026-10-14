package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves contract bundles through their life cycle and keeps a journal of what it did. */
public record ContractBundleDesk(
        ContractBundleStore store,
        ContractBundleValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ContractBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ContractBundleStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void finish(String code, String reason) {
        ContractBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("contract bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ContractBundleStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (ContractBundle item : store.list()) {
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
