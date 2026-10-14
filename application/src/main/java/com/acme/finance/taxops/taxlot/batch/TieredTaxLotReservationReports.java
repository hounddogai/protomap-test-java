package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredTaxLotReservationReports {
    private TieredTaxLotReservationReports() {}

    public static TieredTaxLotReservationReport buildTieredTaxLotReservationReport(String title, List<TieredTaxLotReservation> items, Clock clock) {
        Map<String, List<TieredTaxLotReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredTaxLotReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredTaxLotReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredTaxLotReservationReport(title, totals, counts, clock.now());
    }
}
