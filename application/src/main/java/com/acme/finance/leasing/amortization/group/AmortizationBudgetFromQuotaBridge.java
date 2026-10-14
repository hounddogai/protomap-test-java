package com.acme.finance.leasing.amortization.group;

import com.acme.finance.leasing.lease.threshold.LeaseQuota;
import com.acme.finance.leasing.lease.threshold.LeaseScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationBudgetFromQuotaBridge {
    private AmortizationBudgetFromQuotaBridge() {}

    public static Map<String, Double> summarizeLeaseQuotasForBudget(List<LeaseQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationBudget> deriveAmortizationBudgetsFromQuota(List<LeaseQuota> items) {
        List<AmortizationBudget> out = new ArrayList<>();
        for (LeaseQuota item : items) {
            AmortizationBudget derived = AmortizationBudgets.newAmortizationBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAmortizationBudget(AmortizationBudget item) {
        return LeaseScorePolicies.leaseScoreBucket(item.netValue());
    }
}
