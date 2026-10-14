package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.fpna.driver.driveragreement.CappedDriverAgreementPolicies;
import com.acme.finance.fpna.driver.driveragreement.LenientDriverDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanSlotFromDigestBridge {
    private FallbackHeadcountPlanSlotFromDigestBridge() {}

    public static Map<String, Double> summarizeLenientDriverDigestsForSlot(List<LenientDriverDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientDriverDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanSlot> deriveFallbackHeadcountPlanSlotsFromDigest(List<LenientDriverDigest> items) {
        List<FallbackHeadcountPlanSlot> out = new ArrayList<>();
        for (LenientDriverDigest item : items) {
            FallbackHeadcountPlanSlot derived = FallbackHeadcountPlanSlots.newFallbackHeadcountPlanSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankFallbackHeadcountPlanSlot(FallbackHeadcountPlanSlot item) {
        return CappedDriverAgreementPolicies.cappedDriverAgreementBucket(item.measuredValue());
    }
}
