package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.taxops.taxlot.review.TaxLotTemplate;
import com.acme.finance.taxops.taxlot.review.TaxLotTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalNexusAdjustmentFromTemplateBridge {
    private GlobalNexusAdjustmentFromTemplateBridge() {}

    public static Map<String, Double> summarizeTaxLotTemplatesForAdjustment(List<TaxLotTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalNexusAdjustment> deriveGlobalNexusAdjustmentsFromTemplate(List<TaxLotTemplate> items) {
        List<GlobalNexusAdjustment> out = new ArrayList<>();
        for (TaxLotTemplate item : items) {
            GlobalNexusAdjustment derived = GlobalNexusAdjustments.newGlobalNexusAdjustment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveGlobalNexusAdjustment(GlobalNexusAdjustment item) {
        return TaxLotTemplatePolicies.classifyTaxLotTemplate(item.adjustedValue());
    }
}
