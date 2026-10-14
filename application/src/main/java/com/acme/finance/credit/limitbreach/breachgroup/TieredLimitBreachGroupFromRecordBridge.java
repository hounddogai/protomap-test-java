package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.credit.covenant.agreement.CovenantAgreementPolicies;
import com.acme.finance.credit.covenant.agreement.FallbackCovenantRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredLimitBreachGroupFromRecordBridge {
    private TieredLimitBreachGroupFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackCovenantRecordsForGroup(List<FallbackCovenantRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCovenantRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredLimitBreachGroup> deriveTieredLimitBreachGroupsFromRecord(List<FallbackCovenantRecord> items) {
        List<TieredLimitBreachGroup> out = new ArrayList<>();
        for (FallbackCovenantRecord item : items) {
            TieredLimitBreachGroup derived = TieredLimitBreachGroups.newTieredLimitBreachGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveTieredLimitBreachGroup(TieredLimitBreachGroup item) {
        return CovenantAgreementPolicies.covenantAgreementWeight(1, true);
    }
}
