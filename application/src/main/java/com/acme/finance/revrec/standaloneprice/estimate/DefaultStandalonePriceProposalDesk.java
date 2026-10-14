package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves default standalone price proposals through their life cycle and keeps a journal of what it did. */
public record DefaultStandalonePriceProposalDesk(
        DefaultStandalonePriceProposalStore store,
        DefaultStandalonePriceProposalValidator validator,
        Clock clock,
        List<String> journal,
        DefaultStandalonePriceProposalEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void open(String code) {
        DefaultStandalonePriceProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default standalone price proposal %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(DefaultStandalonePriceProposalStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void settle(String code, String reason) {
        DefaultStandalonePriceProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default standalone price proposal %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(DefaultStandalonePriceProposalStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double score(String code) {
        DefaultStandalonePriceProposal item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("default standalone price proposal %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (DefaultStandalonePriceProposal item : store.list()) {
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
