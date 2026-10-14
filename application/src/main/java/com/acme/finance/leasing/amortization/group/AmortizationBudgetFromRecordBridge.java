package com.acme.finance.leasing.amortization.group;

import com.acme.finance.leasing.rightofuse.draft.RightOfUseRecord;
import com.acme.finance.leasing.rightofuse.draft.RightOfUseRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationBudgetFromRecordBridge {
    private AmortizationBudgetFromRecordBridge() {}

    public static Map<String, Double> summarizeRightOfUseRecordsForBudget(List<RightOfUseRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationBudget> deriveAmortizationBudgetsFromRecord(List<RightOfUseRecord> items) {
        List<AmortizationBudget> out = new ArrayList<>();
        for (RightOfUseRecord item : items) {
            AmortizationBudget derived = AmortizationBudgets.newAmortizationBudget(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateAmortizationBudget(AmortizationBudget item) {
        return RightOfUseRecordPolicies.rightOfUseRecordWeight(8, true);
    }
}
