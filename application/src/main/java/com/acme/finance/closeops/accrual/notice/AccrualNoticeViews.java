package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualNoticeViews {
    private AccrualNoticeViews() {}

    public static AccrualNoticeView toAccrualNoticeView(AccrualNotice item) {
        return new AccrualNoticeView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getOwnerId(), 80),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualNoticeView> toAccrualNoticeViews(List<AccrualNotice> items) {
        List<AccrualNoticeView> views = new ArrayList<>();
        for (AccrualNotice item : items) {
            views.add(toAccrualNoticeView(item));
        }
        return views;
    }

    public static double sumAccrualNoticeView(AccrualNoticeView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedWeight + (double) parsedGraceDays + (double) parsedVersion;
    }
}
