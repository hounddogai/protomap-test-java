package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.leasing.paymentschedule.agreement.PaymentScheduleAgreement;
import com.acme.finance.leasing.paymentschedule.agreement.PaymentScheduleAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveRightOfUseQuotaFromAgreementBridge {
    private AdaptiveRightOfUseQuotaFromAgreementBridge() {}

    public static Map<String, Double> summarizePaymentScheduleAgreementsForQuota(List<PaymentScheduleAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveRightOfUseQuota> deriveAdaptiveRightOfUseQuotasFromAgreement(List<PaymentScheduleAgreement> items) {
        List<AdaptiveRightOfUseQuota> out = new ArrayList<>();
        for (PaymentScheduleAgreement item : items) {
            AdaptiveRightOfUseQuota derived = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAdaptiveRightOfUseQuota(AdaptiveRightOfUseQuota item) {
        return PaymentScheduleAgreementPolicies.paymentScheduleAgreementBucket(item.weightedExposure());
    }
}
