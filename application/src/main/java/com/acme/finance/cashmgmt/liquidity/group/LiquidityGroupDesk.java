package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves liquidity groups through their life cycle and keeps a journal of what it did. */
public record LiquidityGroupDesk(
        LiquidityGroupStore store,
        LiquidityGroupValidator validator,
        Clock clock,
        List<String> journal,
        LiquidityGroupEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        LiquidityGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity group %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LiquidityGroupStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void settle(String code, String reason) {
        LiquidityGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity group %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LiquidityGroupStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public double score(String code) {
        LiquidityGroup item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("liquidity group %s not found", code));
        }
        double result = engine.run(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int reviewStale(int cutoff) {
        int changed = 0;
        for (LiquidityGroup item : store.list()) {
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
