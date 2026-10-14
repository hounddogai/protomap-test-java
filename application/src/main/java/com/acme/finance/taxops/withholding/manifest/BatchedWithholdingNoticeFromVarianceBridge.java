package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.taxops.taxreturn.returnaudit.FallbackTaxReturnAuditPolicies;
import com.acme.finance.taxops.taxreturn.returnaudit.LegacyTaxReturnVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedWithholdingNoticeFromVarianceBridge {
    private BatchedWithholdingNoticeFromVarianceBridge() {}

    public static Map<String, Double> summarizeLegacyTaxReturnVariancesForNotice(List<LegacyTaxReturnVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyTaxReturnVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedWithholdingNotice> deriveBatchedWithholdingNoticesFromVariance(List<LegacyTaxReturnVariance> items) {
        List<BatchedWithholdingNotice> out = new ArrayList<>();
        for (LegacyTaxReturnVariance item : items) {
            BatchedWithholdingNotice derived = BatchedWithholdingNotices.newBatchedWithholdingNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeBatchedWithholdingNotice(BatchedWithholdingNotice item) {
        return FallbackTaxReturnAuditPolicies.fallbackTaxReturnAuditWeight(6, true);
    }
}
