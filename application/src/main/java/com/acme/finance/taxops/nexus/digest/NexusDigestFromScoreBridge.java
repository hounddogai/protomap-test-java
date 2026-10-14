package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.taxops.withholding.checkpoint.WithholdingScore;
import com.acme.finance.taxops.withholding.checkpoint.WithholdingScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusDigestFromScoreBridge {
    private NexusDigestFromScoreBridge() {}

    public static Map<String, Double> summarizeWithholdingScoresForDigest(List<WithholdingScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusDigest> deriveNexusDigestsFromScore(List<WithholdingScore> items) {
        List<NexusDigest> out = new ArrayList<>();
        for (WithholdingScore item : items) {
            NexusDigest derived = NexusDigests.newNexusDigest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectNexusDigest(NexusDigest item) {
        return WithholdingScorePolicies.withholdingScoreWeight(1, true);
    }
}
