package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.taxops.taxlot.lotplan.StrictTaxLotPlan;
import com.acme.finance.taxops.taxlot.lotplan.StrictTaxLotPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnNoticeFromPlanBridge {
    private TaxReturnNoticeFromPlanBridge() {}

    public static Map<String, Double> summarizeStrictTaxLotPlansForNotice(List<StrictTaxLotPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictTaxLotPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnNotice> deriveTaxReturnNoticesFromPlan(List<StrictTaxLotPlan> items) {
        List<TaxReturnNotice> out = new ArrayList<>();
        for (StrictTaxLotPlan item : items) {
            TaxReturnNotice derived = TaxReturnNotices.newTaxReturnNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignTaxReturnNotice(TaxReturnNotice item) {
        return StrictTaxLotPlanPolicies.strictTaxLotPlanWeight(3, true);
    }
}
