package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseSummaryViews {
    private RightOfUseSummaryViews() {}

    public static RightOfUseSummaryView toRightOfUseSummaryView(RightOfUseSummary item) {
        return new RightOfUseSummaryView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCountry(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseSummaryView> toRightOfUseSummaryViews(List<RightOfUseSummary> items) {
        List<RightOfUseSummaryView> views = new ArrayList<>();
        for (RightOfUseSummary item : items) {
            views.add(toRightOfUseSummaryView(item));
        }
        return views;
    }

    public static double sumRightOfUseSummaryView(RightOfUseSummaryView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRatio;
    }
}
