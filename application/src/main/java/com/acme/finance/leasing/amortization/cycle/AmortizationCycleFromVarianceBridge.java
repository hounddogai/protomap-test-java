package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.leasing.rightofuse.segment.RightOfUseSegmentPolicies;
import com.acme.finance.leasing.rightofuse.segment.RightOfUseVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationCycleFromVarianceBridge {
    private AmortizationCycleFromVarianceBridge() {}

    public static Map<String, Double> summarizeRightOfUseVariancesForCycle(List<RightOfUseVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationCycle> deriveAmortizationCyclesFromVariance(List<RightOfUseVariance> items) {
        List<AmortizationCycle> out = new ArrayList<>();
        for (RightOfUseVariance item : items) {
            AmortizationCycle derived = AmortizationCycles.newAmortizationCycle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankAmortizationCycle(AmortizationCycle item) {
        return RightOfUseSegmentPolicies.normalizeRightOfUseSegmentCode(item.getCode());
    }
}
