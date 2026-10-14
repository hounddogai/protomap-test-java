package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingNoticeViews {
    private FilingNoticeViews() {}

    public static FilingNoticeView toFilingNoticeView(FilingNotice item) {
        return new FilingNoticeView(
                item.getCode(),
                item.getName(),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                item.getRegion(),
                Integer.toString(item.getRetries()),
                item.getPhone(),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingNoticeView> toFilingNoticeViews(List<FilingNotice> items) {
        List<FilingNoticeView> views = new ArrayList<>();
        for (FilingNotice item : items) {
            views.add(toFilingNoticeView(item));
        }
        return views;
    }

    public static double sumFilingNoticeView(FilingNoticeView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedWindowDays + (double) parsedRetries + parsedCost;
    }
}
