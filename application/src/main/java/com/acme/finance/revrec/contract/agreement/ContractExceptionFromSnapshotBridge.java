package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.revrec.schedule.agreement.LegacyScheduleSnapshot;
import com.acme.finance.revrec.schedule.agreement.ScheduleAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractExceptionFromSnapshotBridge {
    private ContractExceptionFromSnapshotBridge() {}

    public static Map<String, Double> summarizeLegacyScheduleSnapshotsForException(List<LegacyScheduleSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyScheduleSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ContractException> deriveContractExceptionsFromSnapshot(List<LegacyScheduleSnapshot> items) {
        List<ContractException> out = new ArrayList<>();
        for (LegacyScheduleSnapshot item : items) {
            ContractException derived = ContractExceptions.newContractException(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitContractException(ContractException item) {
        return ScheduleAssignmentPolicies.scheduleAssignmentWeight(3, true);
    }
}
