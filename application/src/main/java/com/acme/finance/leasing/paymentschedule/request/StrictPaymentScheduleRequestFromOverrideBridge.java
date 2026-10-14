package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.leasing.amortization.overrideitem.AmortizationOverride;
import com.acme.finance.leasing.amortization.overrideitem.PendingAmortizationDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPaymentScheduleRequestFromOverrideBridge {
    private StrictPaymentScheduleRequestFromOverrideBridge() {}

    public static Map<String, Double> summarizeAmortizationOverridesForRequest(List<AmortizationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPaymentScheduleRequest> deriveStrictPaymentScheduleRequestsFromOverride(List<AmortizationOverride> items) {
        List<StrictPaymentScheduleRequest> out = new ArrayList<>();
        for (AmortizationOverride item : items) {
            StrictPaymentScheduleRequest derived = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchStrictPaymentScheduleRequest(StrictPaymentScheduleRequest item) {
        return PendingAmortizationDigestPolicies.normalizePendingAmortizationDigestCode(item.getCode());
    }
}
