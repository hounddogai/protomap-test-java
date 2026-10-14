package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.fpna.driver.summary.PendingDriverSummary;
import com.acme.finance.fpna.driver.summary.PrimaryDriverSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverAgreementFromSummaryBridge {
    private DriverAgreementFromSummaryBridge() {}

    public static Map<String, Double> summarizePendingDriverSummariesForAgreement(List<PendingDriverSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingDriverSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DriverAgreement> deriveDriverAgreementsFromSummary(List<PendingDriverSummary> items) {
        List<DriverAgreement> out = new ArrayList<>();
        for (PendingDriverSummary item : items) {
            DriverAgreement derived = DriverAgreements.newDriverAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyDriverAgreement(DriverAgreement item) {
        return PrimaryDriverSchedulePolicies.normalizePrimaryDriverScheduleCode(item.getCode());
    }
}
