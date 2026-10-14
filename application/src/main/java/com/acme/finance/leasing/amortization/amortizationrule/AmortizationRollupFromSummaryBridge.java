package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.leasing.rightofuse.exception.LenientRightOfUseSlotPolicies;
import com.acme.finance.leasing.rightofuse.exception.RightOfUseSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationRollupFromSummaryBridge {
    private AmortizationRollupFromSummaryBridge() {}

    public static Map<String, Double> summarizeRightOfUseSummariesForRollup(List<RightOfUseSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationRollup> deriveAmortizationRollupsFromSummary(List<RightOfUseSummary> items) {
        List<AmortizationRollup> out = new ArrayList<>();
        for (RightOfUseSummary item : items) {
            AmortizationRollup derived = AmortizationRollups.newAmortizationRollup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankAmortizationRollup(AmortizationRollup item) {
        return LenientRightOfUseSlotPolicies.lenientRightOfUseSlotBucket(item.adjustedLoad());
    }
}
