package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.fpna.headcountplan.template.HeadcountPlanAgreement;
import com.acme.finance.fpna.headcountplan.template.HeadcountPlanAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanAdjustmentFromAgreementBridge {
    private FallbackHeadcountPlanAdjustmentFromAgreementBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanAgreementsForAdjustment(List<HeadcountPlanAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanAdjustment> deriveFallbackHeadcountPlanAdjustmentsFromAgreement(List<HeadcountPlanAgreement> items) {
        List<FallbackHeadcountPlanAdjustment> out = new ArrayList<>();
        for (HeadcountPlanAgreement item : items) {
            FallbackHeadcountPlanAdjustment derived = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFallbackHeadcountPlanAdjustment(FallbackHeadcountPlanAdjustment item) {
        return HeadcountPlanAgreementPolicies.classifyHeadcountPlanAgreement(item.weightedExposure());
    }
}
