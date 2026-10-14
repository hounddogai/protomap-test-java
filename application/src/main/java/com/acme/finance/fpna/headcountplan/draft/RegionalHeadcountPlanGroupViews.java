package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalHeadcountPlanGroupViews {
    private RegionalHeadcountPlanGroupViews() {}

    public static RegionalHeadcountPlanGroupView toRegionalHeadcountPlanGroupView(RegionalHeadcountPlanGroup item) {
        return new RegionalHeadcountPlanGroupView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getContactEmail(), 120),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getSummary(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalHeadcountPlanGroupView> toRegionalHeadcountPlanGroupViews(List<RegionalHeadcountPlanGroup> items) {
        List<RegionalHeadcountPlanGroupView> views = new ArrayList<>();
        for (RegionalHeadcountPlanGroup item : items) {
            views.add(toRegionalHeadcountPlanGroupView(item));
        }
        return views;
    }

    public static double sumRegionalHeadcountPlanGroupView(RegionalHeadcountPlanGroupView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedTaxRate + (double) parsedCreatedAt + (double) parsedPriority;
    }
}
