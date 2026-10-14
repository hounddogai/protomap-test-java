package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves seasonal cash position templates through their life cycle and keeps a journal of what it did. */
public record SeasonalCashPositionTemplateManager(
        SeasonalCashPositionTemplateStore store,
        SeasonalCashPositionTemplateValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        SeasonalCashPositionTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal cash position template %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(SeasonalCashPositionTemplateStatus.APPROVED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is approved", code));
    }

    public void finish(String code, String reason) {
        SeasonalCashPositionTemplate item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("seasonal cash position template %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(SeasonalCashPositionTemplateStatus.WITHDRAWN);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is withdrawn: %s", code, reason));
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (SeasonalCashPositionTemplate item : store.list()) {
            if (item.isTerminal()) {
                continue;
            }
            if (item.getUpdatedAt() > cutoff) {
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
