package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationNoticeViews {
    private AllocationNoticeViews() {}

    public static AllocationNoticeView toAllocationNoticeView(AllocationNotice item) {
        return new AllocationNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSource(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getTenorDays()),
                item.getUnit(),
                item.getExternalRef(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationNoticeView> toAllocationNoticeViews(List<AllocationNotice> items) {
        List<AllocationNoticeView> views = new ArrayList<>();
        for (AllocationNotice item : items) {
            views.add(toAllocationNoticeView(item));
        }
        return views;
    }

    public static double sumAllocationNoticeView(AllocationNoticeView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedMargin + (double) parsedAttempts + (double) parsedTenorDays;
    }
}
