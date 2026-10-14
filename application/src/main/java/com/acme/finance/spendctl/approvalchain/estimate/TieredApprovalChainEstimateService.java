package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves tiered approval chain estimates through their life cycle and keeps a journal of what it did. */
public record TieredApprovalChainEstimateService(
        TieredApprovalChainEstimateStore store,
        TieredApprovalChainEstimateValidator validator,
        Clock clock,
        List<String> journal,
        TieredApprovalChainEstimateEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        TieredApprovalChainEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered approval chain estimate %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(TieredApprovalChainEstimateStatus.IN_REVIEW);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is in review", code));
    }

    public void complete(String code, String reason) {
        TieredApprovalChainEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered approval chain estimate %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(TieredApprovalChainEstimateStatus.ARCHIVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is archived: %s", code, reason));
    }

    public double quote(String code) {
        TieredApprovalChainEstimate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("tiered approval chain estimate %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (TieredApprovalChainEstimate item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getStartsAt() > cutoff) {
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
