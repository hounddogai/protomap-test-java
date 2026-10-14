package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.credit.collateral.snapshot.CollateralSnapshot;
import com.acme.finance.credit.collateral.snapshot.CollateralSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalCollateralAgreementFromSnapshotBridge {
    private RegionalCollateralAgreementFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCollateralSnapshotsForAgreement(List<CollateralSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalCollateralAgreement> deriveRegionalCollateralAgreementsFromSnapshot(List<CollateralSnapshot> items) {
        List<RegionalCollateralAgreement> out = new ArrayList<>();
        for (CollateralSnapshot item : items) {
            RegionalCollateralAgreement derived = RegionalCollateralAgreements.newRegionalCollateralAgreement(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRegionalCollateralAgreement(RegionalCollateralAgreement item) {
        return CollateralSnapshotPolicies.normalizeCollateralSnapshotCode(item.getCode());
    }
}
