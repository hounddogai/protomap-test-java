package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDistributionRuleViews {
    private PendingDistributionRuleViews() {}

    public static PendingDistributionRuleView toPendingDistributionRuleView(PendingDistributionRule item) {
        return new PendingDistributionRuleView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDistributionRuleView> toPendingDistributionRuleViews(List<PendingDistributionRule> items) {
        List<PendingDistributionRuleView> views = new ArrayList<>();
        for (PendingDistributionRule item : items) {
            views.add(toPendingDistributionRuleView(item));
        }
        return views;
    }

    public static double sumPendingDistributionRuleView(PendingDistributionRuleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedTaxRate + parsedInterestRate;
    }
}
