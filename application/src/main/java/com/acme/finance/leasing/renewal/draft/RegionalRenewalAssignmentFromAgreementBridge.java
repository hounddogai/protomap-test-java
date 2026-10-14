package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.leasing.paymentschedule.agreement.PaymentScheduleAgreement;
import com.acme.finance.leasing.paymentschedule.agreement.PaymentScheduleAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalRenewalAssignmentFromAgreementBridge {
    private RegionalRenewalAssignmentFromAgreementBridge() {}

    public static Map<String, Double> summarizePaymentScheduleAgreementsForAssignment(List<PaymentScheduleAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalRenewalAssignment> deriveRegionalRenewalAssignmentsFromAgreement(List<PaymentScheduleAgreement> items) {
        List<RegionalRenewalAssignment> out = new ArrayList<>();
        for (PaymentScheduleAgreement item : items) {
            RegionalRenewalAssignment derived = RegionalRenewalAssignments.newRegionalRenewalAssignment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRegionalRenewalAssignment(RegionalRenewalAssignment item) {
        return PaymentScheduleAgreementPolicies.paymentScheduleAgreementBucket(item.effectiveVolume());
    }
}
