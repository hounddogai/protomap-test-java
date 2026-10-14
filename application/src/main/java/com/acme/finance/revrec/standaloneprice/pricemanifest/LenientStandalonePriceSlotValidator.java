package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient standalone price slot. */
public record LenientStandalonePriceSlotValidator(List<LenientStandalonePriceSlotRule> rules) {
    public List<String> validate(LenientStandalonePriceSlot item) {
        List<String> problems = new ArrayList<>();
        for (LenientStandalonePriceSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientStandalonePriceSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientStandalonePriceSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientStandalonePriceSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
