package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.taxops.withholding.estimate.BatchedWithholdingEstimatePolicies;
import com.acme.finance.taxops.withholding.estimate.WithholdingAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotScheduleFromAuditBridge {
    private TaxLotScheduleFromAuditBridge() {}

    public static Map<String, Double> summarizeWithholdingAuditsForSchedule(List<WithholdingAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotSchedule> deriveTaxLotSchedulesFromAudit(List<WithholdingAudit> items) {
        List<TaxLotSchedule> out = new ArrayList<>();
        for (WithholdingAudit item : items) {
            TaxLotSchedule derived = TaxLotSchedules.newTaxLotSchedule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankTaxLotSchedule(TaxLotSchedule item) {
        return BatchedWithholdingEstimatePolicies.classifyBatchedWithholdingEstimate(item.effectiveExposure());
    }
}
