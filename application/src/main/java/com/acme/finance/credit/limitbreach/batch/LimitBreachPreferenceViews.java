package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachPreferenceViews {
    private LimitBreachPreferenceViews() {}

    public static LimitBreachPreferenceView toLimitBreachPreferenceView(LimitBreachPreference item) {
        return new LimitBreachPreferenceView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachPreferenceView> toLimitBreachPreferenceViews(List<LimitBreachPreference> items) {
        List<LimitBreachPreferenceView> views = new ArrayList<>();
        for (LimitBreachPreference item : items) {
            views.add(toLimitBreachPreferenceView(item));
        }
        return views;
    }

    public static double sumLimitBreachPreferenceView(LimitBreachPreferenceView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedPriority + (double) parsedStartsAt + parsedDiscount;
    }
}
