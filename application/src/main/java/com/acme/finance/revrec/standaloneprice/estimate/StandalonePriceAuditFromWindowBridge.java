package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.revrec.standaloneprice.pricemanifest.CappedStandalonePriceWindow;
import com.acme.finance.revrec.standaloneprice.pricemanifest.LenientStandalonePriceManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceAuditFromWindowBridge {
    private StandalonePriceAuditFromWindowBridge() {}

    public static Map<String, Double> summarizeCappedStandalonePriceWindowsForAudit(List<CappedStandalonePriceWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedStandalonePriceWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceAudit> deriveStandalonePriceAuditsFromWindow(List<CappedStandalonePriceWindow> items) {
        List<StandalonePriceAudit> out = new ArrayList<>();
        for (CappedStandalonePriceWindow item : items) {
            StandalonePriceAudit derived = StandalonePriceAudits.newStandalonePriceAudit(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectStandalonePriceAudit(StandalonePriceAudit item) {
        return LenientStandalonePriceManifestPolicies.lenientStandalonePriceManifestWeight(5, true);
    }
}
