package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalHeadcountPlanTierViews {
    private RegionalHeadcountPlanTierViews() {}

    public static RegionalHeadcountPlanTierView toRegionalHeadcountPlanTierView(RegionalHeadcountPlanTier item) {
        return new RegionalHeadcountPlanTierView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getCountry(),
                item.getContactEmail(),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalHeadcountPlanTierView> toRegionalHeadcountPlanTierViews(List<RegionalHeadcountPlanTier> items) {
        List<RegionalHeadcountPlanTierView> views = new ArrayList<>();
        for (RegionalHeadcountPlanTier item : items) {
            views.add(toRegionalHeadcountPlanTierView(item));
        }
        return views;
    }

    public static double sumRegionalHeadcountPlanTierView(RegionalHeadcountPlanTierView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
