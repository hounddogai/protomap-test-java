package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalCollateralAgreementReports {
    private RegionalCollateralAgreementReports() {}

    public static RegionalCollateralAgreementReport buildRegionalCollateralAgreementReport(String title, List<RegionalCollateralAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalCollateralAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalCollateralAgreementReport(title, totals, counts, clock.now());
    }
}
