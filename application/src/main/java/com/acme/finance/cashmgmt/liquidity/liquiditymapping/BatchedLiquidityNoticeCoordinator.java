package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves batched liquidity notices through their life cycle and keeps a journal of what it did. */
public record BatchedLiquidityNoticeCoordinator(
        BatchedLiquidityNoticeStore store,
        BatchedLiquidityNoticeValidator validator,
        Clock clock,
        List<String> journal,
        BatchedLiquidityNoticeEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        BatchedLiquidityNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched liquidity notice %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(BatchedLiquidityNoticeStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        BatchedLiquidityNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched liquidity notice %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(BatchedLiquidityNoticeStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double evaluate(String code) {
        BatchedLiquidityNotice item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("batched liquidity notice %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (BatchedLiquidityNotice item : store.list()) {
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
