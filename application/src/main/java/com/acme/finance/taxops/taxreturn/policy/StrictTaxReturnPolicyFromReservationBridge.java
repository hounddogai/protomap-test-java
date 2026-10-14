package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.taxops.taxlot.plan.ScheduledTaxLotReservation;
import com.acme.finance.taxops.taxlot.plan.TaxLotSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictTaxReturnPolicyFromReservationBridge {
    private StrictTaxReturnPolicyFromReservationBridge() {}

    public static Map<String, Double> summarizeScheduledTaxLotReservationsForPolicy(List<ScheduledTaxLotReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledTaxLotReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictTaxReturnPolicy> deriveStrictTaxReturnPoliciesFromReservation(List<ScheduledTaxLotReservation> items) {
        List<StrictTaxReturnPolicy> out = new ArrayList<>();
        for (ScheduledTaxLotReservation item : items) {
            StrictTaxReturnPolicy derived = StrictTaxReturnPolicies.newStrictTaxReturnPolicy(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignStrictTaxReturnPolicy(StrictTaxReturnPolicy item) {
        return TaxLotSnapshotPolicies.taxLotSnapshotBucket(item.projectedTotal());
    }
}
