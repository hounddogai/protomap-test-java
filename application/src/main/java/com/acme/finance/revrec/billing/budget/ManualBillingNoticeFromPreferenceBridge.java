package com.acme.finance.revrec.billing.budget;

import com.acme.finance.revrec.contract.contractagreement.ContractMetricPolicies;
import com.acme.finance.revrec.contract.contractagreement.ContractPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualBillingNoticeFromPreferenceBridge {
    private ManualBillingNoticeFromPreferenceBridge() {}

    public static Map<String, Double> summarizeContractPreferencesForNotice(List<ContractPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualBillingNotice> deriveManualBillingNoticesFromPreference(List<ContractPreference> items) {
        List<ManualBillingNotice> out = new ArrayList<>();
        for (ContractPreference item : items) {
            ManualBillingNotice derived = ManualBillingNotices.newManualBillingNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceManualBillingNotice(ManualBillingNotice item) {
        return ContractMetricPolicies.contractMetricWeight(7, true);
    }
}
