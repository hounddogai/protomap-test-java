package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.List;

/** Moves adaptive standalone price bundles through their life cycle and keeps a journal of what it did. */
public record AdaptiveStandalonePriceBundleDesk(
        AdaptiveStandalonePriceBundleStore store,
        AdaptiveStandalonePriceBundleValidator validator,
        Clock clock,
        List<String> journal,
        AdaptiveStandalonePriceBundleEngine engine) {
    private void note(String message) {
        journal.add(String.format("%s %s", clock.now(), message));
    }

    public void submit(String code) {
        AdaptiveStandalonePriceBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive standalone price bundle %s not found", code));
        }
        try {
            validator.requireValid(item);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("validate: " + failure.getMessage(), failure);
        }
        try {
            item.moveTo(AdaptiveStandalonePriceBundleStatus.VALIDATED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("move: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is validated", code));
    }

    public void complete(String code, String reason) {
        AdaptiveStandalonePriceBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive standalone price bundle %s not found", code));
        }
        if (item.isTerminal()) {
            note(String.format("%s already closed", code));
            return;
        }
        try {
            item.moveTo(AdaptiveStandalonePriceBundleStatus.RETIRED);
        } catch (IllegalStateException failure) {
            throw new IllegalStateException("close: " + failure.getMessage(), failure);
        }
        store.save(item);
        note(String.format("%s is retired: %s", code, reason));
    }

    public double evaluate(String code) {
        AdaptiveStandalonePriceBundle item = store.find(code).orElse(null);
        if (item == null) {
            throw new IllegalStateException(String.format("adaptive standalone price bundle %s not found", code));
        }
        double result = engine.price(item);
        note(String.format("%s evaluated at %s", code, result));
        return result;
    }

    public int sweep(int cutoff) {
        int changed = 0;
        for (AdaptiveStandalonePriceBundle item : store.list()) {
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
