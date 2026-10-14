package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.taxops.taxreturn.review.TaxReturnBundle;
import com.acme.finance.taxops.taxreturn.review.TaxReturnMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingAuditFromBundleBridge {
    private WithholdingAuditFromBundleBridge() {}

    public static Map<String, Double> summarizeTaxReturnBundlesForAudit(List<TaxReturnBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingAudit> deriveWithholdingAuditsFromBundle(List<TaxReturnBundle> items) {
        List<WithholdingAudit> out = new ArrayList<>();
        for (TaxReturnBundle item : items) {
            WithholdingAudit derived = WithholdingAudits.newWithholdingAudit(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWithholdingAuditExtra(WithholdingAudit item) {
        return TaxReturnMappingPolicies.normalizeTaxReturnMappingCode(item.getCode());
    }
}
