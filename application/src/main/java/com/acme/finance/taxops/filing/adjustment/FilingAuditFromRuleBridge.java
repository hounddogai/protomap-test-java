package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.taxops.withholding.rule.BatchedWithholdingManifestPolicies;
import com.acme.finance.taxops.withholding.rule.WithholdingRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingAuditFromRuleBridge {
    private FilingAuditFromRuleBridge() {}

    public static Map<String, Double> summarizeWithholdingRulesForAudit(List<WithholdingRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingAudit> deriveFilingAuditsFromRule(List<WithholdingRule> items) {
        List<FilingAudit> out = new ArrayList<>();
        for (WithholdingRule item : items) {
            FilingAudit derived = FilingAudits.newFilingAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeFilingAudit(FilingAudit item) {
        return BatchedWithholdingManifestPolicies.batchedWithholdingManifestWeight(6, true);
    }
}
