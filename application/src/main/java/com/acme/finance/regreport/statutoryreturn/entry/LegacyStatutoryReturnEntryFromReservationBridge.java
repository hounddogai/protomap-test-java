package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.regreport.validation.reservation.AdaptiveValidationRollupPolicies;
import com.acme.finance.regreport.validation.reservation.ValidationReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyStatutoryReturnEntryFromReservationBridge {
    private LegacyStatutoryReturnEntryFromReservationBridge() {}

    public static Map<String, Double> summarizeValidationReservationsForEntry(List<ValidationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyStatutoryReturnEntry> deriveLegacyStatutoryReturnEntriesFromReservation(List<ValidationReservation> items) {
        List<LegacyStatutoryReturnEntry> out = new ArrayList<>();
        for (ValidationReservation item : items) {
            LegacyStatutoryReturnEntry derived = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateLegacyStatutoryReturnEntry(LegacyStatutoryReturnEntry item) {
        return AdaptiveValidationRollupPolicies.normalizeAdaptiveValidationRollupCode(item.getCode());
    }
}
