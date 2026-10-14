package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.closeops.journal.journalpreference.StrictJournalPreference;
import com.acme.finance.closeops.journal.journalpreference.StrictJournalPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalReservationFromPreferenceBridge {
    private JournalReservationFromPreferenceBridge() {}

    public static Map<String, Double> summarizeStrictJournalPreferencesForReservation(List<StrictJournalPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictJournalPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalReservation> deriveJournalReservationsFromPreference(List<StrictJournalPreference> items) {
        List<JournalReservation> out = new ArrayList<>();
        for (StrictJournalPreference item : items) {
            JournalReservation derived = JournalReservations.newJournalReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleJournalReservation(JournalReservation item) {
        return StrictJournalPreferencePolicies.strictJournalPreferenceBucket(item.weightedValue());
    }
}
