package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.regreport.validation.digest.LegacyValidationDigestPolicies;
import com.acme.finance.regreport.validation.digest.ValidationSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalAttestationNoticeFromScheduleBridge {
    private RegionalAttestationNoticeFromScheduleBridge() {}

    public static Map<String, Double> summarizeValidationSchedulesForNotice(List<ValidationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalAttestationNotice> deriveRegionalAttestationNoticesFromSchedule(List<ValidationSchedule> items) {
        List<RegionalAttestationNotice> out = new ArrayList<>();
        for (ValidationSchedule item : items) {
            RegionalAttestationNotice derived = RegionalAttestationNotices.newRegionalAttestationNotice(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileRegionalAttestationNotice(RegionalAttestationNotice item) {
        return LegacyValidationDigestPolicies.legacyValidationDigestWeight(7, true);
    }
}
