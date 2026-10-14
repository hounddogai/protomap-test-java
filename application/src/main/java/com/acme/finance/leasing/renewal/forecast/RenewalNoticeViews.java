package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalNoticeViews {
    private RenewalNoticeViews() {}

    public static RenewalNoticeView toRenewalNoticeView(RenewalNotice item) {
        return new RenewalNoticeView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getChannel(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalNoticeView> toRenewalNoticeViews(List<RenewalNotice> items) {
        List<RenewalNoticeView> views = new ArrayList<>();
        for (RenewalNotice item : items) {
            views.add(toRenewalNoticeView(item));
        }
        return views;
    }

    public static double sumRenewalNoticeView(RenewalNoticeView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedEndsAt + parsedFxRate;
    }
}
