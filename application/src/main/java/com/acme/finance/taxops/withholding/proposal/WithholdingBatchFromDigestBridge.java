package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.taxops.withholding.review.GlobalWithholdingDigest;
import com.acme.finance.taxops.withholding.review.WithholdingQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingBatchFromDigestBridge {
    private WithholdingBatchFromDigestBridge() {}

    public static Map<String, Double> summarizeGlobalWithholdingDigestsForBatch(List<GlobalWithholdingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalWithholdingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingBatch> deriveWithholdingBatchesFromDigest(List<GlobalWithholdingDigest> items) {
        List<WithholdingBatch> out = new ArrayList<>();
        for (GlobalWithholdingDigest item : items) {
            WithholdingBatch derived = WithholdingBatches.newWithholdingBatch(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignWithholdingBatch(WithholdingBatch item) {
        return WithholdingQuotaPolicies.normalizeWithholdingQuotaCode(item.getCode());
    }
}
