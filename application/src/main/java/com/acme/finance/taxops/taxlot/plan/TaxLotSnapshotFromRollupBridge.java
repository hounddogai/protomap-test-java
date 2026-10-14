package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.taxops.withholding.profile.StrictWithholdingProfilePolicies;
import com.acme.finance.taxops.withholding.profile.WithholdingRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotSnapshotFromRollupBridge {
    private TaxLotSnapshotFromRollupBridge() {}

    public static Map<String, Double> summarizeWithholdingRollupsForSnapshot(List<WithholdingRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotSnapshot> deriveTaxLotSnapshotsFromRollup(List<WithholdingRollup> items) {
        List<TaxLotSnapshot> out = new ArrayList<>();
        for (WithholdingRollup item : items) {
            TaxLotSnapshot derived = TaxLotSnapshots.newTaxLotSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignTaxLotSnapshot(TaxLotSnapshot item) {
        return StrictWithholdingProfilePolicies.classifyStrictWithholdingProfile(item.effectiveVolume());
    }
}
