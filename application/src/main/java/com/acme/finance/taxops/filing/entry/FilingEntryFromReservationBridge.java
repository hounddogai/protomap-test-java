package com.acme.finance.taxops.filing.entry;

import com.acme.finance.taxops.withholding.reservation.WithholdingReservation;
import com.acme.finance.taxops.withholding.reservation.WithholdingReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingEntryFromReservationBridge {
    private FilingEntryFromReservationBridge() {}

    public static Map<String, Double> summarizeWithholdingReservationsForEntry(List<WithholdingReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingEntry> deriveFilingEntriesFromReservation(List<WithholdingReservation> items) {
        List<FilingEntry> out = new ArrayList<>();
        for (WithholdingReservation item : items) {
            FilingEntry derived = FilingEntries.newFilingEntry(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignFilingEntry(FilingEntry item) {
        return WithholdingReservationPolicies.normalizeWithholdingReservationCode(item.getCode());
    }
}
