package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.leasing.renewal.forecast.RenewalNotice;
import com.acme.finance.leasing.renewal.forecast.RenewalNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationVarianceFromNoticeBridge {
    private AmortizationVarianceFromNoticeBridge() {}

    public static Map<String, Double> summarizeRenewalNoticesForVariance(List<RenewalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationVariance> deriveAmortizationVariancesFromNotice(List<RenewalNotice> items) {
        List<AmortizationVariance> out = new ArrayList<>();
        for (RenewalNotice item : items) {
            AmortizationVariance derived = AmortizationVariances.newAmortizationVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignAmortizationVariance(AmortizationVariance item) {
        return RenewalNoticePolicies.normalizeRenewalNoticeCode(item.getCode());
    }
}
