package com.acme.finance.regreport.template.summary;

import com.acme.finance.regreport.attestation.threshold.AttestationBaselinePolicies;
import com.acme.finance.regreport.attestation.threshold.AttestationBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryTemplateScoreFromBundleBridge {
    private PrimaryTemplateScoreFromBundleBridge() {}

    public static Map<String, Double> summarizeAttestationBundlesForScore(List<AttestationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryTemplateScore> derivePrimaryTemplateScoresFromBundle(List<AttestationBundle> items) {
        List<PrimaryTemplateScore> out = new ArrayList<>();
        for (AttestationBundle item : items) {
            PrimaryTemplateScore derived = PrimaryTemplateScores.newPrimaryTemplateScore(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePrimaryTemplateScore(PrimaryTemplateScore item) {
        return AttestationBaselinePolicies.normalizeAttestationBaselineCode(item.getCode());
    }
}
