package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationRuleViews {
    private RegionalAllocationRuleViews() {}

    public static RegionalAllocationRuleView toRegionalAllocationRuleView(RegionalAllocationRule item) {
        return new RegionalAllocationRuleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getTimezone(), 80),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationRuleView> toRegionalAllocationRuleViews(List<RegionalAllocationRule> items) {
        List<RegionalAllocationRuleView> views = new ArrayList<>();
        for (RegionalAllocationRule item : items) {
            views.add(toRegionalAllocationRuleView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationRuleView(RegionalAllocationRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
