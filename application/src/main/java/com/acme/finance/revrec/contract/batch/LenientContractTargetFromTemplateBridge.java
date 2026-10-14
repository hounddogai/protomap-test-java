package com.acme.finance.revrec.contract.batch;

import com.acme.finance.revrec.deferral.window.DeferralRecordPolicies;
import com.acme.finance.revrec.deferral.window.DeferralTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientContractTargetFromTemplateBridge {
    private LenientContractTargetFromTemplateBridge() {}

    public static Map<String, Double> summarizeDeferralTemplatesForTarget(List<DeferralTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LenientContractTarget> deriveLenientContractTargetsFromTemplate(List<DeferralTemplate> items) {
        List<LenientContractTarget> out = new ArrayList<>();
        for (DeferralTemplate item : items) {
            LenientContractTarget derived = LenientContractTargets.newLenientContractTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankLenientContractTarget(LenientContractTarget item) {
        return DeferralRecordPolicies.normalizeDeferralRecordCode(item.getCode());
    }
}
