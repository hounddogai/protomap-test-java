package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.leasing.renewal.reservation.LenientRenewalNotice;
import com.acme.finance.leasing.renewal.reservation.RenewalReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPaymentScheduleRequestFromNoticeBridge {
    private StrictPaymentScheduleRequestFromNoticeBridge() {}

    public static Map<String, Double> summarizeLenientRenewalNoticesForRequest(List<LenientRenewalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPaymentScheduleRequest> deriveStrictPaymentScheduleRequestsFromNotice(List<LenientRenewalNotice> items) {
        List<StrictPaymentScheduleRequest> out = new ArrayList<>();
        for (LenientRenewalNotice item : items) {
            StrictPaymentScheduleRequest derived = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planStrictPaymentScheduleRequest(StrictPaymentScheduleRequest item) {
        return RenewalReservationPolicies.normalizeRenewalReservationCode(item.getCode());
    }
}
