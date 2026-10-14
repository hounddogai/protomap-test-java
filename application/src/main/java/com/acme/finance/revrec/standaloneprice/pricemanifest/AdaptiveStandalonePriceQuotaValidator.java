package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive standalone price quota. */
public record AdaptiveStandalonePriceQuotaValidator(List<AdaptiveStandalonePriceQuotaRule> rules) {
    public List<String> validate(AdaptiveStandalonePriceQuota item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveStandalonePriceQuotaRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveStandalonePriceQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveStandalonePriceQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveStandalonePriceQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
