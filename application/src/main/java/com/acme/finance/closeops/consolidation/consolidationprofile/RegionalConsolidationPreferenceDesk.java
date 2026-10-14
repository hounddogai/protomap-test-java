package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves regional consolidation preferences through their life cycle and keeps a journal of what it did. */
public record RegionalConsolidationPreferenceDesk(
        RegionalConsolidationPreferenceStore store,
        RegionalConsolidationPreferenceValidator validator,
        Clock clock,
        List<String> journal,
        RegionalConsolidationPreferenceEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        RegionalConsolidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional consolidation preference %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(RegionalConsolidationPreferenceStatus.QUEUED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is queued", code));
    }

    public void settle(String code, String reason) {
        RegionalConsolidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional consolidation preference %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(RegionalConsolidationPreferenceStatus.FAILED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is failed: %s", code, reason));
    }

    public double quote(String code) {
        RegionalConsolidationPreference item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("regional consolidation preference %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (RegionalConsolidationPreference item : store.list()) {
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
