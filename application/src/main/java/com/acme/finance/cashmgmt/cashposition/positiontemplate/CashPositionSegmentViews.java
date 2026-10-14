package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionSegmentViews {
    private CashPositionSegmentViews() {}

    public static CashPositionSegmentView toCashPositionSegmentView(CashPositionSegment item) {
        return new CashPositionSegmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSource(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getName(), 120),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionSegmentView> toCashPositionSegmentViews(List<CashPositionSegment> items) {
        List<CashPositionSegmentView> views = new ArrayList<>();
        for (CashPositionSegment item : items) {
            views.add(toCashPositionSegmentView(item));
        }
        return views;
    }

    public static double sumCashPositionSegmentView(CashPositionSegmentView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedGraceDays + parsedExposure;
    }
}
