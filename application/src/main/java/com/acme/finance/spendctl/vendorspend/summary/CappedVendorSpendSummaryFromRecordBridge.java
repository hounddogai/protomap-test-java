package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.spendctl.vendorspend.recorditem.VendorSpendRecord;
import com.acme.finance.spendctl.vendorspend.recorditem.VendorSpendRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedVendorSpendSummaryFromRecordBridge {
    private CappedVendorSpendSummaryFromRecordBridge() {}

    public static Map<String, Double> summarizeVendorSpendRecordsForSummary(List<VendorSpendRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedVendorSpendSummary> deriveCappedVendorSpendSummariesFromRecord(List<VendorSpendRecord> items) {
        List<CappedVendorSpendSummary> out = new ArrayList<>();
        for (VendorSpendRecord item : items) {
            CappedVendorSpendSummary derived = CappedVendorSpendSummaries.newCappedVendorSpendSummary(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planCappedVendorSpendSummary(CappedVendorSpendSummary item) {
        return VendorSpendRecordPolicies.vendorSpendRecordWeight(7, true);
    }
}
