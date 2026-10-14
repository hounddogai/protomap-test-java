package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.regreport.filing.filingcheckpoint.CappedFilingAssignmentPolicies;
import com.acme.finance.regreport.filing.filingcheckpoint.ScheduledFilingCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalStatutoryReturnGroupFromCheckpointBridge {
    private SeasonalStatutoryReturnGroupFromCheckpointBridge() {}

    public static Map<String, Double> summarizeScheduledFilingCheckpointsForGroup(List<ScheduledFilingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledFilingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalStatutoryReturnGroup> deriveSeasonalStatutoryReturnGroupsFromCheckpoint(List<ScheduledFilingCheckpoint> items) {
        List<SeasonalStatutoryReturnGroup> out = new ArrayList<>();
        for (ScheduledFilingCheckpoint item : items) {
            SeasonalStatutoryReturnGroup derived = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileSeasonalStatutoryReturnGroup(SeasonalStatutoryReturnGroup item) {
        return CappedFilingAssignmentPolicies.cappedFilingAssignmentBucket(item.adjustedVolume());
    }
}
