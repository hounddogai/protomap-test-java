package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientScheduleSummaryViews {
    private LenientScheduleSummaryViews() {}

    public static LenientScheduleSummaryView toLenientScheduleSummaryView(LenientScheduleSummary item) {
        return new LenientScheduleSummaryView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getContactEmail(), 64),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientScheduleSummaryView> toLenientScheduleSummaryViews(List<LenientScheduleSummary> items) {
        List<LenientScheduleSummaryView> views = new ArrayList<>();
        for (LenientScheduleSummary item : items) {
            views.add(toLenientScheduleSummaryView(item));
        }
        return views;
    }

    public static double sumLenientScheduleSummaryView(LenientScheduleSummaryView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedPrincipal + parsedCeiling + parsedDiscount;
    }
}
