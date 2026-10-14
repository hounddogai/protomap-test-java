package com.acme.finance.regreport.filing.score;

import com.acme.finance.regreport.template.plan.TemplateEstimatePolicies;
import com.acme.finance.regreport.template.plan.TemplateRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingAssignmentFromRecordBridge {
    private FilingAssignmentFromRecordBridge() {}

    public static Map<String, Double> summarizeTemplateRecordsForAssignment(List<TemplateRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingAssignment> deriveFilingAssignmentsFromRecord(List<TemplateRecord> items) {
        List<FilingAssignment> out = new ArrayList<>();
        for (TemplateRecord item : items) {
            FilingAssignment derived = FilingAssignments.newFilingAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFilingAssignment(FilingAssignment item) {
        return TemplateEstimatePolicies.normalizeTemplateEstimateCode(item.getCode());
    }
}
