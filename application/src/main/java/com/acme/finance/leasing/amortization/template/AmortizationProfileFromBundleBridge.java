package com.acme.finance.leasing.amortization.template;

import com.acme.finance.leasing.rightofuse.metric.RightOfUseAgreementPolicies;
import com.acme.finance.leasing.rightofuse.metric.RightOfUseBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationProfileFromBundleBridge {
    private AmortizationProfileFromBundleBridge() {}

    public static Map<String, Double> summarizeRightOfUseBundlesForProfile(List<RightOfUseBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationProfile> deriveAmortizationProfilesFromBundle(List<RightOfUseBundle> items) {
        List<AmortizationProfile> out = new ArrayList<>();
        for (RightOfUseBundle item : items) {
            AmortizationProfile derived = AmortizationProfiles.newAmortizationProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeAmortizationProfile(AmortizationProfile item) {
        return RightOfUseAgreementPolicies.normalizeRightOfUseAgreementCode(item.getCode());
    }
}
