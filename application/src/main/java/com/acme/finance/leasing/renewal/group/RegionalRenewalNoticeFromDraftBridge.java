package com.acme.finance.leasing.renewal.group;

import com.acme.finance.leasing.lease.agreement.LeaseDraft;
import com.acme.finance.leasing.lease.agreement.LeaseTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalRenewalNoticeFromDraftBridge {
    private RegionalRenewalNoticeFromDraftBridge() {}

    public static Map<String, Double> summarizeLeaseDraftsForNotice(List<LeaseDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalRenewalNotice> deriveRegionalRenewalNoticesFromDraft(List<LeaseDraft> items) {
        List<RegionalRenewalNotice> out = new ArrayList<>();
        for (LeaseDraft item : items) {
            RegionalRenewalNotice derived = RegionalRenewalNotices.newRegionalRenewalNotice(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankRegionalRenewalNotice(RegionalRenewalNotice item) {
        return LeaseTemplatePolicies.leaseTemplateWeight(5, true);
    }
}
