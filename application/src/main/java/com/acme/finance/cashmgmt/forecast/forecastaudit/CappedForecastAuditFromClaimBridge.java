package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.cashmgmt.bankstatement.statementclaim.StrictBankStatementClaim;
import com.acme.finance.cashmgmt.bankstatement.statementclaim.StrictBankStatementClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedForecastAuditFromClaimBridge {
    private CappedForecastAuditFromClaimBridge() {}

    public static Map<String, Double> summarizeStrictBankStatementClaimsForAudit(List<StrictBankStatementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictBankStatementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedForecastAudit> deriveCappedForecastAuditsFromClaim(List<StrictBankStatementClaim> items) {
        List<CappedForecastAudit> out = new ArrayList<>();
        for (StrictBankStatementClaim item : items) {
            CappedForecastAudit derived = CappedForecastAudits.newCappedForecastAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCappedForecastAudit(CappedForecastAudit item) {
        return StrictBankStatementClaimPolicies.normalizeStrictBankStatementClaimCode(item.getCode());
    }
}
