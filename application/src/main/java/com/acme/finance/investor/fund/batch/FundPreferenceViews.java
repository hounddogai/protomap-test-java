package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundPreferenceViews {
    private FundPreferenceViews() {}

    public static FundPreferenceView toFundPreferenceView(FundPreference item) {
        return new FundPreferenceView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                item.getLocale(),
                Text.truncate(item.getLedgerCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getReviewer(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundPreferenceView> toFundPreferenceViews(List<FundPreference> items) {
        List<FundPreferenceView> views = new ArrayList<>();
        for (FundPreference item : items) {
            views.add(toFundPreferenceView(item));
        }
        return views;
    }

    public static double sumFundPreferenceView(FundPreferenceView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedPrincipal + parsedBudget;
    }
}
