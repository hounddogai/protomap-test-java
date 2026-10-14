package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves manual liquidity schedules through their life cycle and keeps a journal of what it did. */
public record ManualLiquidityScheduleService(
        ManualLiquidityScheduleStore store,
        ManualLiquidityScheduleValidator validator,
        Clock clock,
        List<String> journal,
        ManualLiquidityScheduleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        ManualLiquiditySchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual liquidity schedule %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(ManualLiquidityScheduleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void settle(String code, String reason) {
        ManualLiquiditySchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual liquidity schedule %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(ManualLiquidityScheduleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double quote(String code) {
        ManualLiquiditySchedule item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("manual liquidity schedule %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (ManualLiquiditySchedule item : store.list()) {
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
