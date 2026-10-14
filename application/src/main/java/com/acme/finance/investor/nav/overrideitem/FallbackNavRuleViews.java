package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNavRuleViews {
    private FallbackNavRuleViews() {}

    public static FallbackNavRuleView toFallbackNavRuleView(FallbackNavRule item) {
        return new FallbackNavRuleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getFiscalPeriod(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getSummary(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackNavRuleView> toFallbackNavRuleViews(List<FallbackNavRule> items) {
        List<FallbackNavRuleView> views = new ArrayList<>();
        for (FallbackNavRule item : items) {
            views.add(toFallbackNavRuleView(item));
        }
        return views;
    }

    public static double sumFallbackNavRuleView(FallbackNavRuleView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedStartsAt + (double) parsedWindowDays + parsedInterestRate;
    }
}
