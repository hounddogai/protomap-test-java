package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.leasing.renewal.tier.RenewalAgreement;
import com.acme.finance.leasing.renewal.tier.RenewalTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalScheduleFromAgreementBridge {
    private RenewalScheduleFromAgreementBridge() {}

    public static Map<String, Double> summarizeRenewalAgreementsForSchedule(List<RenewalAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalSchedule> deriveRenewalSchedulesFromAgreement(List<RenewalAgreement> items) {
        List<RenewalSchedule> out = new ArrayList<>();
        for (RenewalAgreement item : items) {
            RenewalSchedule derived = RenewalSchedules.newRenewalSchedule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleRenewalSchedule(RenewalSchedule item) {
        return RenewalTierPolicies.renewalTierWeight(8, true);
    }
}
