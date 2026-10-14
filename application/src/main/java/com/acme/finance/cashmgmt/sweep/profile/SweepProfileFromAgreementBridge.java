package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.cashmgmt.cashposition.rule.CashPositionAgreement;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepProfileFromAgreementBridge {
    private SweepProfileFromAgreementBridge() {}

    public static Map<String, Double> summarizeCashPositionAgreementsForProfile(List<CashPositionAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SweepProfile> deriveSweepProfilesFromAgreement(List<CashPositionAgreement> items) {
        List<SweepProfile> out = new ArrayList<>();
        for (CashPositionAgreement item : items) {
            SweepProfile derived = SweepProfiles.newSweepProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankSweepProfile(SweepProfile item) {
        return CashPositionAuditPolicies.classifyCashPositionAudit(item.weightedVolume());
    }
}
