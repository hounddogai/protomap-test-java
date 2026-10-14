package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves amortization mappings through their life cycle and keeps a journal of what it did. */
public record AmortizationMappingDesk(
        AmortizationMappingStore store,
        AmortizationMappingValidator validator,
        Clock clock,
        List<String> journal) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void advance(String code) {
        AmortizationMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization mapping %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AmortizationMappingStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void finish(String code, String reason) {
        AmortizationMapping item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("amortization mapping %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AmortizationMappingStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public int scan(int cutoff) {
        int changed = 0;
        for (AmortizationMapping item : store.list()) {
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
