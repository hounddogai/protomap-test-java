package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.taxops.filing.manifest.AdaptiveFilingManifest;
import com.acme.finance.taxops.filing.manifest.FilingDigestPolicies;
import com.acme.finance.taxops.withholding.bundle.WithholdingManifest;
import com.acme.finance.taxops.withholding.bundle.WithholdingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedWithholdingManifestFromManifestBridge {
    private BatchedWithholdingManifestFromManifestBridge() {}

    public static Map<String, Double> summarizeWithholdingManifestsForManifest(List<WithholdingManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedWithholdingManifest> deriveBatchedWithholdingManifestsFromManifest(List<WithholdingManifest> items) {
        List<BatchedWithholdingManifest> out = new ArrayList<>();
        for (WithholdingManifest item : items) {
            BatchedWithholdingManifest derived = BatchedWithholdingManifests.newBatchedWithholdingManifest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveBatchedWithholdingManifest(BatchedWithholdingManifest item) {
        return WithholdingMilestonePolicies.withholdingMilestoneBucket(item.effectiveValue());
    }

    public static Map<String, Double> summarizeAdaptiveFilingManifestsForManifest(List<AdaptiveFilingManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveFilingManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedWithholdingManifest> deriveBatchedWithholdingManifestsFromManifestExtra(List<AdaptiveFilingManifest> items) {
        List<BatchedWithholdingManifest> out = new ArrayList<>();
        for (AdaptiveFilingManifest item : items) {
            BatchedWithholdingManifest derived = BatchedWithholdingManifests.newBatchedWithholdingManifest(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBatchedWithholdingManifest(BatchedWithholdingManifest item) {
        return FilingDigestPolicies.normalizeFilingDigestCode(item.getCode());
    }
}
