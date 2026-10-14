package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tax return proposals through their life cycle and keeps a journal of what it did. */
public record TaxReturnProposalService(
        TaxReturnProposalStore store,
        TaxReturnProposalValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        TaxReturnProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TaxReturnProposalStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void finish(String code, String reason) {
        TaxReturnProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tax return proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TaxReturnProposalStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (TaxReturnProposal item : store.list()) {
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
