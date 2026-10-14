package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.taxops.provision.window.LenientProvisionWindow;
import com.acme.finance.taxops.provision.window.LenientProvisionWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotRecordFromWindowBridge {
    private TaxLotRecordFromWindowBridge() {}

    public static Map<String, Double> summarizeLenientProvisionWindowsForRecord(List<LenientProvisionWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientProvisionWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotRecord> deriveTaxLotRecordsFromWindow(List<LenientProvisionWindow> items) {
        List<TaxLotRecord> out = new ArrayList<>();
        for (LenientProvisionWindow item : items) {
            TaxLotRecord derived = TaxLotRecords.newTaxLotRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitTaxLotRecord(TaxLotRecord item) {
        return LenientProvisionWindowPolicies.lenientProvisionWindowBucket(item.effectiveTotal());
    }
}
