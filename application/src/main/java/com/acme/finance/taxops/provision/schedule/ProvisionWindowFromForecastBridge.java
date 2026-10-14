package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.taxops.taxreturn.group.TaxReturnForecast;
import com.acme.finance.taxops.taxreturn.group.TaxReturnSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionWindowFromForecastBridge {
    private ProvisionWindowFromForecastBridge() {}

    public static Map<String, Double> summarizeTaxReturnForecastsForWindow(List<TaxReturnForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionWindow> deriveProvisionWindowsFromForecast(List<TaxReturnForecast> items) {
        List<ProvisionWindow> out = new ArrayList<>();
        for (TaxReturnForecast item : items) {
            ProvisionWindow derived = ProvisionWindows.newProvisionWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planProvisionWindow(ProvisionWindow item) {
        return TaxReturnSlotPolicies.taxReturnSlotWeight(6, true);
    }
}
