package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundTemplateViews {
    private FundTemplateViews() {}

    public static FundTemplateView toFundTemplateView(FundTemplate item) {
        return new FundTemplateView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundTemplateView> toFundTemplateViews(List<FundTemplate> items) {
        List<FundTemplateView> views = new ArrayList<>();
        for (FundTemplate item : items) {
            views.add(toFundTemplateView(item));
        }
        return views;
    }

    public static double sumFundTemplateView(FundTemplateView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
