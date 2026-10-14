package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.taxops.taxlot.request.TaxLotAssignment;
import com.acme.finance.taxops.taxlot.request.TaxLotAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotSlotFromAssignmentBridge {
    private TaxLotSlotFromAssignmentBridge() {}

    public static Map<String, Double> summarizeTaxLotAssignmentsForSlot(List<TaxLotAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotSlot> deriveTaxLotSlotsFromAssignment(List<TaxLotAssignment> items) {
        List<TaxLotSlot> out = new ArrayList<>();
        for (TaxLotAssignment item : items) {
            TaxLotSlot derived = TaxLotSlots.newTaxLotSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleTaxLotSlot(TaxLotSlot item) {
        return TaxLotAssignmentPolicies.classifyTaxLotAssignment(item.effectiveTotal());
    }
}
