package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves primary distribution proposals through their life cycle and keeps a journal of what it did. */
public record PrimaryDistributionProposalManager(
        PrimaryDistributionProposalStore store,
        PrimaryDistributionProposalValidator validator,
        Clock clock,
        List<String> journal,
        PrimaryDistributionProposalEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        PrimaryDistributionProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary distribution proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(PrimaryDistributionProposalStatus.GRANTED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is granted", code));
    }

    public void close(String code, String reason) {
        PrimaryDistributionProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary distribution proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(PrimaryDistributionProposalStatus.EXPIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is expired: %s", code, reason));
    }

    public double quote(String code) {
        PrimaryDistributionProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("primary distribution proposal %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (PrimaryDistributionProposal item : store.list()) {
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
