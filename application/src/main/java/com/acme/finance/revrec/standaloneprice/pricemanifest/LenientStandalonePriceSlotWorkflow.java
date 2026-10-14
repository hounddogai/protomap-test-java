package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves lenient standalone price slots through their life cycle and keeps a journal of what it did. */
public record LenientStandalonePriceSlotWorkflow(
        LenientStandalonePriceSlotStore store,
        LenientStandalonePriceSlotValidator validator,
        Clock clock,
        List<String> journal,
        LenientStandalonePriceSlotEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void start(String code) {
        LenientStandalonePriceSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient standalone price slot %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(LenientStandalonePriceSlotStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void retire(String code, String reason) {
        LenientStandalonePriceSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient standalone price slot %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(LenientStandalonePriceSlotStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double estimate(String code) {
        LenientStandalonePriceSlot item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("lenient standalone price slot %s not found", code));
        }
        double result = engine.evaluate(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int audit(int cutoff) {
        int changed = 0;
        for (LenientStandalonePriceSlot item : store.list()) {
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
