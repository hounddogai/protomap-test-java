package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.taxops.taxlot.group.DefaultTaxLotGroupPolicies;
import com.acme.finance.taxops.taxlot.group.TaxLotAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnDigestFromAuditBridge {
    private TaxReturnDigestFromAuditBridge() {}

    public static Map<String, Double> summarizeTaxLotAuditsForDigest(List<TaxLotAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnDigest> deriveTaxReturnDigestsFromAudit(List<TaxLotAudit> items) {
        List<TaxReturnDigest> out = new ArrayList<>();
        for (TaxLotAudit item : items) {
            TaxReturnDigest derived = TaxReturnDigests.newTaxReturnDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreTaxReturnDigest(TaxReturnDigest item) {
        return DefaultTaxLotGroupPolicies.defaultTaxLotGroupBucket(item.projectedValue());
    }
}
