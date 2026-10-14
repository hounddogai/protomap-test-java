package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.fpna.driver.overrideitem.DriverBaselinePolicies;
import com.acme.finance.fpna.driver.overrideitem.DriverNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationRecordFromNoticeBridge {
    private AllocationRecordFromNoticeBridge() {}

    public static Map<String, Double> summarizeDriverNoticesForRecord(List<DriverNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationRecord> deriveAllocationRecordsFromNotice(List<DriverNotice> items) {
        List<AllocationRecord> out = new ArrayList<>();
        for (DriverNotice item : items) {
            AllocationRecord derived = AllocationRecords.newAllocationRecord(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignAllocationRecord(AllocationRecord item) {
        return DriverBaselinePolicies.classifyDriverBaseline(item.measuredValue());
    }
}
