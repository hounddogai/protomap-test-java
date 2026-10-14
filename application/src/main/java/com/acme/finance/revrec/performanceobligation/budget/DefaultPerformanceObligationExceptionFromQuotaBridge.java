package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.revrec.contract.recorditem.ContractQuota;
import com.acme.finance.revrec.contract.recorditem.ContractQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultPerformanceObligationExceptionFromQuotaBridge {
    private DefaultPerformanceObligationExceptionFromQuotaBridge() {}

    public static Map<String, Double> summarizeContractQuotasForException(List<ContractQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultPerformanceObligationException> deriveDefaultPerformanceObligationExceptionsFromQuota(List<ContractQuota> items) {
        List<DefaultPerformanceObligationException> out = new ArrayList<>();
        for (ContractQuota item : items) {
            DefaultPerformanceObligationException derived = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planDefaultPerformanceObligationException(DefaultPerformanceObligationException item) {
        return ContractQuotaPolicies.classifyContractQuota(item.adjustedVolume());
    }
}
