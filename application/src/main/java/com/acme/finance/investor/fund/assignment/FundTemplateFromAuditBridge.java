package com.acme.finance.investor.fund.assignment;

import com.acme.finance.investor.capitalcall.cycle.CapitalCallAudit;
import com.acme.finance.investor.capitalcall.cycle.CapitalCallAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundTemplateFromAuditBridge {
    private FundTemplateFromAuditBridge() {}

    public static Map<String, Double> summarizeCapitalCallAuditsForTemplate(List<CapitalCallAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FundTemplate> deriveFundTemplatesFromAudit(List<CapitalCallAudit> items) {
        List<FundTemplate> out = new ArrayList<>();
        for (CapitalCallAudit item : items) {
            FundTemplate derived = FundTemplates.newFundTemplate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateFundTemplate(FundTemplate item) {
        return CapitalCallAuditPolicies.capitalCallAuditBucket(item.measuredValue());
    }
}
