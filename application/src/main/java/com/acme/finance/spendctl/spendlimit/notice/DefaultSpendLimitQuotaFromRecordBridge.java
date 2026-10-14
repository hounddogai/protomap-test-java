package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.spendctl.vendorspend.recorditem.RollingVendorSpendBaselinePolicies;
import com.acme.finance.spendctl.vendorspend.recorditem.VendorSpendRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultSpendLimitQuotaFromRecordBridge {
    private DefaultSpendLimitQuotaFromRecordBridge() {}

    public static Map<String, Double> summarizeVendorSpendRecordsForQuota(List<VendorSpendRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultSpendLimitQuota> deriveDefaultSpendLimitQuotasFromRecord(List<VendorSpendRecord> items) {
        List<DefaultSpendLimitQuota> out = new ArrayList<>();
        for (VendorSpendRecord item : items) {
            DefaultSpendLimitQuota derived = DefaultSpendLimitQuotas.newDefaultSpendLimitQuota(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyDefaultSpendLimitQuota(DefaultSpendLimitQuota item) {
        return RollingVendorSpendBaselinePolicies.rollingVendorSpendBaselineBucket(item.projectedValue());
    }
}
