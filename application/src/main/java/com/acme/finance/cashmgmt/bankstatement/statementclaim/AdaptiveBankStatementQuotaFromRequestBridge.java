package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.cashmgmt.bankstatement.agreement.FallbackBankStatementRequest;
import com.acme.finance.cashmgmt.bankstatement.agreement.FallbackBankStatementRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveBankStatementQuotaFromRequestBridge {
    private AdaptiveBankStatementQuotaFromRequestBridge() {}

    public static Map<String, Double> summarizeFallbackBankStatementRequestsForQuota(List<FallbackBankStatementRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackBankStatementRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveBankStatementQuota> deriveAdaptiveBankStatementQuotasFromRequest(List<FallbackBankStatementRequest> items) {
        List<AdaptiveBankStatementQuota> out = new ArrayList<>();
        for (FallbackBankStatementRequest item : items) {
            AdaptiveBankStatementQuota derived = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAdaptiveBankStatementQuota(AdaptiveBankStatementQuota item) {
        return FallbackBankStatementRequestPolicies.normalizeFallbackBankStatementRequestCode(item.getCode());
    }
}
