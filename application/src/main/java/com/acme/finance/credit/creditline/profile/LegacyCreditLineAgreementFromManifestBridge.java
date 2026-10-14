package com.acme.finance.credit.creditline.profile;

import com.acme.finance.credit.exposure.exposuresegment.ExposureTargetPolicies;
import com.acme.finance.credit.exposure.exposuresegment.LenientExposureManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCreditLineAgreementFromManifestBridge {
    private LegacyCreditLineAgreementFromManifestBridge() {}

    public static Map<String, Double> summarizeLenientExposureManifestsForAgreement(List<LenientExposureManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientExposureManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCreditLineAgreement> deriveLegacyCreditLineAgreementsFromManifest(List<LenientExposureManifest> items) {
        List<LegacyCreditLineAgreement> out = new ArrayList<>();
        for (LenientExposureManifest item : items) {
            LegacyCreditLineAgreement derived = LegacyCreditLineAgreements.newLegacyCreditLineAgreement(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLegacyCreditLineAgreement(LegacyCreditLineAgreement item) {
        return ExposureTargetPolicies.normalizeExposureTargetCode(item.getCode());
    }
}
