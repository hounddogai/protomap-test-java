package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureQuotaViews {
    private ExposureQuotaViews() {}

    public static ExposureQuotaView toExposureQuotaView(ExposureQuota item) {
        return new ExposureQuotaView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getContactEmail(), 40),
                item.getChannel(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getGraceDays()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureQuotaView> toExposureQuotaViews(List<ExposureQuota> items) {
        List<ExposureQuotaView> views = new ArrayList<>();
        for (ExposureQuota item : items) {
            views.add(toExposureQuotaView(item));
        }
        return views;
    }

    public static double sumExposureQuotaView(ExposureQuotaView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedBookingDate + parsedThreshold + parsedPrincipal;
    }
}
