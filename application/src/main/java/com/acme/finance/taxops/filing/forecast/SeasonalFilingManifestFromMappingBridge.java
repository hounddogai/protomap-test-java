package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.taxops.taxlot.checkpoint.TaxLotMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFilingManifestFromMappingBridge {
    private SeasonalFilingManifestFromMappingBridge() {}

    public static Map<String, Double> summarizeTaxLotMappingsForManifest(List<TaxLotMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFilingManifest> deriveSeasonalFilingManifestsFromMapping(List<TaxLotMapping> items) {
        List<SeasonalFilingManifest> out = new ArrayList<>();
        for (TaxLotMapping item : items) {
            SeasonalFilingManifest derived = SeasonalFilingManifests.newSeasonalFilingManifest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }
}
