package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.leasing.lease.milestone.LeaseLedger;
import com.acme.finance.leasing.lease.milestone.LeaseLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalRightOfUseMappingFromLedgerBridge {
    private RegionalRightOfUseMappingFromLedgerBridge() {}

    public static Map<String, Double> summarizeLeaseLedgersForMapping(List<LeaseLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalRightOfUseMapping> deriveRegionalRightOfUseMappingsFromLedger(List<LeaseLedger> items) {
        List<RegionalRightOfUseMapping> out = new ArrayList<>();
        for (LeaseLedger item : items) {
            RegionalRightOfUseMapping derived = RegionalRightOfUseMappings.newRegionalRightOfUseMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRegionalRightOfUseMapping(RegionalRightOfUseMapping item) {
        return LeaseLedgerPolicies.normalizeLeaseLedgerCode(item.getCode());
    }
}
