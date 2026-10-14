package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalWithholdingRuleViews {
    private RegionalWithholdingRuleViews() {}

    public static RegionalWithholdingRuleView toRegionalWithholdingRuleView(RegionalWithholdingRule item) {
        return new RegionalWithholdingRuleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getNotes(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBookingDate()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalWithholdingRuleView> toRegionalWithholdingRuleViews(List<RegionalWithholdingRule> items) {
        List<RegionalWithholdingRuleView> views = new ArrayList<>();
        for (RegionalWithholdingRule item : items) {
            views.add(toRegionalWithholdingRuleView(item));
        }
        return views;
    }

    public static double sumRegionalWithholdingRuleView(RegionalWithholdingRuleView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedMinimum + (double) parsedLimit + (double) parsedEndsAt;
    }
}
