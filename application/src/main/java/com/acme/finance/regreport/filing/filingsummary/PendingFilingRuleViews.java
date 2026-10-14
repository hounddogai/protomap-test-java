package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingFilingRuleViews {
    private PendingFilingRuleViews() {}

    public static PendingFilingRuleView toPendingFilingRuleView(PendingFilingRule item) {
        return new PendingFilingRuleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingFilingRuleView> toPendingFilingRuleViews(List<PendingFilingRule> items) {
        List<PendingFilingRuleView> views = new ArrayList<>();
        for (PendingFilingRule item : items) {
            views.add(toPendingFilingRuleView(item));
        }
        return views;
    }

    public static double sumPendingFilingRuleView(PendingFilingRuleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedVersion + parsedPrincipal;
    }
}
