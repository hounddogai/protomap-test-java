package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultHeadcountPlanPreferenceViews {
    private DefaultHeadcountPlanPreferenceViews() {}

    public static DefaultHeadcountPlanPreferenceView toDefaultHeadcountPlanPreferenceView(DefaultHeadcountPlanPreference item) {
        return new DefaultHeadcountPlanPreferenceView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRetries()),
                item.getNotes(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getGlAccount(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultHeadcountPlanPreferenceView> toDefaultHeadcountPlanPreferenceViews(List<DefaultHeadcountPlanPreference> items) {
        List<DefaultHeadcountPlanPreferenceView> views = new ArrayList<>();
        for (DefaultHeadcountPlanPreference item : items) {
            views.add(toDefaultHeadcountPlanPreferenceView(item));
        }
        return views;
    }

    public static double sumDefaultHeadcountPlanPreferenceView(DefaultHeadcountPlanPreferenceView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedRetries + parsedRate + (double) parsedValueDate;
    }
}
