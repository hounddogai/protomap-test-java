package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.spendctl.approvalchain.threshold.GlobalApprovalChainPreference;
import com.acme.finance.spendctl.approvalchain.threshold.GlobalApprovalChainPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultReceiptTemplateFromPreferenceBridge {
    private DefaultReceiptTemplateFromPreferenceBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainPreferencesForTemplate(List<GlobalApprovalChainPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultReceiptTemplate> deriveDefaultReceiptTemplatesFromPreference(List<GlobalApprovalChainPreference> items) {
        List<DefaultReceiptTemplate> out = new ArrayList<>();
        for (GlobalApprovalChainPreference item : items) {
            DefaultReceiptTemplate derived = DefaultReceiptTemplates.newDefaultReceiptTemplate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleDefaultReceiptTemplate(DefaultReceiptTemplate item) {
        return GlobalApprovalChainPreferencePolicies.globalApprovalChainPreferenceWeight(3, true);
    }
}
