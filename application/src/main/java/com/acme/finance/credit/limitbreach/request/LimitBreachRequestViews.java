package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachRequestViews {
    private LimitBreachRequestViews() {}

    public static LimitBreachRequestView toLimitBreachRequestView(LimitBreachRequest item) {
        return new LimitBreachRequestView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getExternalRef(), 120),
                Text.truncate(item.getNotes(), 64),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachRequestView> toLimitBreachRequestViews(List<LimitBreachRequest> items) {
        List<LimitBreachRequestView> views = new ArrayList<>();
        for (LimitBreachRequest item : items) {
            views.add(toLimitBreachRequestView(item));
        }
        return views;
    }

    public static double sumLimitBreachRequestView(LimitBreachRequestView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
