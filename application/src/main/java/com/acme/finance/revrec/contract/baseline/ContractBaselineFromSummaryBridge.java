package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.revrec.schedule.schedulesummary.LenientScheduleSummary;
import com.acme.finance.revrec.schedule.schedulesummary.LenientScheduleSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractBaselineFromSummaryBridge {
    private ContractBaselineFromSummaryBridge() {}

    public static Map<String, Double> summarizeLenientScheduleSummariesForBaseline(List<LenientScheduleSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientScheduleSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ContractBaseline> deriveContractBaselinesFromSummary(List<LenientScheduleSummary> items) {
        List<ContractBaseline> out = new ArrayList<>();
        for (LenientScheduleSummary item : items) {
            ContractBaseline derived = ContractBaselines.newContractBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyContractBaseline(ContractBaseline item) {
        return LenientScheduleSummaryPolicies.classifyLenientScheduleSummary(item.netVolume());
    }
}
