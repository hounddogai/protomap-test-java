package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.revrec.schedule.schedulenotice.SchedulePolicyPolicies;
import com.acme.finance.revrec.schedule.schedulenotice.StrictScheduleNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveStandalonePriceWindowFromNoticeBridge {
    private AdaptiveStandalonePriceWindowFromNoticeBridge() {}

    public static Map<String, Double> summarizeStrictScheduleNoticesForWindow(List<StrictScheduleNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictScheduleNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveStandalonePriceWindow> deriveAdaptiveStandalonePriceWindowsFromNotice(List<StrictScheduleNotice> items) {
        List<AdaptiveStandalonePriceWindow> out = new ArrayList<>();
        for (StrictScheduleNotice item : items) {
            AdaptiveStandalonePriceWindow derived = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitAdaptiveStandalonePriceWindow(AdaptiveStandalonePriceWindow item) {
        return SchedulePolicyPolicies.normalizeSchedulePolicyCode(item.getCode());
    }
}
