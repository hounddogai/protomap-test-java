package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnRuleViews {
    private StatutoryReturnRuleViews() {}

    public static StatutoryReturnRuleView toStatutoryReturnRuleView(StatutoryReturnRule item) {
        return new StatutoryReturnRuleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getOwnerId(), 120),
                item.getCategory(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getCounterparty(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnRuleView> toStatutoryReturnRuleViews(List<StatutoryReturnRule> items) {
        List<StatutoryReturnRuleView> views = new ArrayList<>();
        for (StatutoryReturnRule item : items) {
            views.add(toStatutoryReturnRuleView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnRuleView(StatutoryReturnRuleView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedRevision + parsedWeight + (double) parsedExpiresAt;
    }
}
