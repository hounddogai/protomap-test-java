package com.acme.finance.credit.covenant.audit;

import com.acme.finance.credit.covenant.template.CovenantTemplate;
import com.acme.finance.credit.covenant.template.ManualCovenantDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledCovenantAuditFromTemplateBridge {
    private ScheduledCovenantAuditFromTemplateBridge() {}

    public static Map<String, Double> summarizeCovenantTemplatesForAudit(List<CovenantTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledCovenantAudit> deriveScheduledCovenantAuditsFromTemplate(List<CovenantTemplate> items) {
        List<ScheduledCovenantAudit> out = new ArrayList<>();
        for (CovenantTemplate item : items) {
            ScheduledCovenantAudit derived = ScheduledCovenantAudits.newScheduledCovenantAudit(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateScheduledCovenantAudit(ScheduledCovenantAudit item) {
        return ManualCovenantDigestPolicies.manualCovenantDigestWeight(6, true);
    }
}
