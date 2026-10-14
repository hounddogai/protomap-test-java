package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.regreport.validation.template.ValidationBudget;
import com.acme.finance.regreport.validation.template.ValidationPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingMappingFromBudgetBridge {
    private FilingMappingFromBudgetBridge() {}

    public static Map<String, Double> summarizeValidationBudgetsForMapping(List<ValidationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingMapping> deriveFilingMappingsFromBudget(List<ValidationBudget> items) {
        List<FilingMapping> out = new ArrayList<>();
        for (ValidationBudget item : items) {
            FilingMapping derived = FilingMappings.newFilingMapping(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyFilingMapping(FilingMapping item) {
        return ValidationPlanPolicies.validationPlanBucket(item.netValue());
    }
}
