package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.taxops.nexus.metric.NexusReservation;
import com.acme.finance.taxops.nexus.metric.PendingNexusQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingForecastFromReservationBridge {
    private WithholdingForecastFromReservationBridge() {}

    public static Map<String, Double> summarizeNexusReservationsForForecast(List<NexusReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingForecast> deriveWithholdingForecastsFromReservation(List<NexusReservation> items) {
        List<WithholdingForecast> out = new ArrayList<>();
        for (NexusReservation item : items) {
            WithholdingForecast derived = WithholdingForecasts.newWithholdingForecast(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeWithholdingForecast(WithholdingForecast item) {
        return PendingNexusQuotaPolicies.normalizePendingNexusQuotaCode(item.getCode());
    }
}
