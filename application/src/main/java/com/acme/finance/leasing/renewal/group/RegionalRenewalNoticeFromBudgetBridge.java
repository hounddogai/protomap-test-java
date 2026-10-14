package com.acme.finance.leasing.renewal.group;

import com.acme.finance.leasing.rightofuse.digest.ManualRightOfUseAuditPolicies;
import com.acme.finance.leasing.rightofuse.digest.RegionalRightOfUseBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalRenewalNoticeFromBudgetBridge {
    private RegionalRenewalNoticeFromBudgetBridge() {}

    public static Map<String, Double> summarizeRegionalRightOfUseBudgetsForNotice(List<RegionalRightOfUseBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalRightOfUseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalRenewalNotice> deriveRegionalRenewalNoticesFromBudget(List<RegionalRightOfUseBudget> items) {
        List<RegionalRenewalNotice> out = new ArrayList<>();
        for (RegionalRightOfUseBudget item : items) {
            RegionalRenewalNotice derived = RegionalRenewalNotices.newRegionalRenewalNotice(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveRegionalRenewalNotice(RegionalRenewalNotice item) {
        return ManualRightOfUseAuditPolicies.classifyManualRightOfUseAudit(item.effectiveExposure());
    }
}
