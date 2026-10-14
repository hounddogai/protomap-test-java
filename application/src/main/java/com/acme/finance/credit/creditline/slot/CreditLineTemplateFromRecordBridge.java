package com.acme.finance.credit.creditline.slot;

import com.acme.finance.credit.collateral.recorditem.CollateralBundlePolicies;
import com.acme.finance.credit.collateral.recorditem.CollateralRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineTemplateFromRecordBridge {
    private CreditLineTemplateFromRecordBridge() {}

    public static Map<String, Double> summarizeCollateralRecordsForTemplate(List<CollateralRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineTemplate> deriveCreditLineTemplatesFromRecord(List<CollateralRecord> items) {
        List<CreditLineTemplate> out = new ArrayList<>();
        for (CollateralRecord item : items) {
            CreditLineTemplate derived = CreditLineTemplates.newCreditLineTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleCreditLineTemplate(CreditLineTemplate item) {
        return CollateralBundlePolicies.collateralBundleBucket(item.measuredValue());
    }
}
