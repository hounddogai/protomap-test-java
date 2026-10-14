package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.taxops.nexus.adjustment.DefaultNexusAdjustment;
import com.acme.finance.taxops.nexus.adjustment.RollingNexusMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryTaxLotThresholdFromAdjustmentBridge {
    private PrimaryTaxLotThresholdFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeDefaultNexusAdjustmentsForThreshold(List<DefaultNexusAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultNexusAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryTaxLotThreshold> derivePrimaryTaxLotThresholdsFromAdjustment(List<DefaultNexusAdjustment> items) {
        List<PrimaryTaxLotThreshold> out = new ArrayList<>();
        for (DefaultNexusAdjustment item : items) {
            PrimaryTaxLotThreshold derived = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPrimaryTaxLotThreshold(PrimaryTaxLotThreshold item) {
        return RollingNexusMappingPolicies.classifyRollingNexusMapping(item.weightedTotal());
    }
}
