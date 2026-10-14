package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.credit.exposure.allocation.AdaptiveExposureAllocationPolicies;
import com.acme.finance.credit.exposure.allocation.ExposureException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureEntryFromExceptionBridge {
    private ExposureEntryFromExceptionBridge() {}

    public static Map<String, Double> summarizeExposureExceptionsForEntry(List<ExposureException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureEntry> deriveExposureEntriesFromException(List<ExposureException> items) {
        List<ExposureEntry> out = new ArrayList<>();
        for (ExposureException item : items) {
            ExposureEntry derived = ExposureEntries.newExposureEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveExposureEntry(ExposureEntry item) {
        return AdaptiveExposureAllocationPolicies.adaptiveExposureAllocationBucket(item.netValue());
    }
}
