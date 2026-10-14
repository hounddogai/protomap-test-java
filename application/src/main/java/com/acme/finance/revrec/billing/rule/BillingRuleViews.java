package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingRuleViews {
    private BillingRuleViews() {}

    public static BillingRuleView toBillingRuleView(BillingRule item) {
        return new BillingRuleView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingRuleView> toBillingRuleViews(List<BillingRule> items) {
        List<BillingRuleView> views = new ArrayList<>();
        for (BillingRule item : items) {
            views.add(toBillingRuleView(item));
        }
        return views;
    }

    public static double sumBillingRuleView(BillingRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedExposure + (double) parsedValueDate + parsedRatio;
    }
}
