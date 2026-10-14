package com.acme.finance.revrec.contract.profile;

import com.acme.finance.revrec.contract.bundle.ContractRequest;
import com.acme.finance.revrec.contract.bundle.SeasonalContractSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalContractQuotaFromRequestBridge {
    private GlobalContractQuotaFromRequestBridge() {}

    public static Map<String, Double> summarizeContractRequestsForQuota(List<ContractRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalContractQuota> deriveGlobalContractQuotasFromRequest(List<ContractRequest> items) {
        List<GlobalContractQuota> out = new ArrayList<>();
        for (ContractRequest item : items) {
            GlobalContractQuota derived = GlobalContractQuotas.newGlobalContractQuota(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceGlobalContractQuota(GlobalContractQuota item) {
        return SeasonalContractSegmentPolicies.classifySeasonalContractSegment(item.projectedExposure());
    }
}
