package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.revrec.deferral.schedule.DeferralDraftPolicies;
import com.acme.finance.revrec.deferral.schedule.DeferralSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingAuditFromScheduleBridge {
    private BillingAuditFromScheduleBridge() {}

    public static Map<String, Double> summarizeDeferralSchedulesForAudit(List<DeferralSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<BillingAudit> deriveBillingAuditsFromSchedule(List<DeferralSchedule> items) {
        List<BillingAudit> out = new ArrayList<>();
        for (DeferralSchedule item : items) {
            BillingAudit derived = BillingAudits.newBillingAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitBillingAudit(BillingAudit item) {
        return DeferralDraftPolicies.normalizeDeferralDraftCode(item.getCode());
    }
}
