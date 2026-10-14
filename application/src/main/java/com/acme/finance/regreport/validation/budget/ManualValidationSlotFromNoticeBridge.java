package com.acme.finance.regreport.validation.budget;

import com.acme.finance.regreport.validation.claim.ValidationAdjustmentPolicies;
import com.acme.finance.regreport.validation.claim.ValidationNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualValidationSlotFromNoticeBridge {
    private ManualValidationSlotFromNoticeBridge() {}

    public static Map<String, Double> summarizeValidationNoticesForSlot(List<ValidationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualValidationSlot> deriveManualValidationSlotsFromNotice(List<ValidationNotice> items) {
        List<ManualValidationSlot> out = new ArrayList<>();
        for (ValidationNotice item : items) {
            ManualValidationSlot derived = ManualValidationSlots.newManualValidationSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeManualValidationSlot(ManualValidationSlot item) {
        return ValidationAdjustmentPolicies.validationAdjustmentWeight(4, true);
    }
}
