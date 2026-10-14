package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTaxLotVarianceViews {
    private DefaultTaxLotVarianceViews() {}

    public static DefaultTaxLotVarianceView toDefaultTaxLotVarianceView(DefaultTaxLotVariance item) {
        return new DefaultTaxLotVarianceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getExpiresAt()),
                item.getLocale(),
                Text.truncate(item.getGlAccount(), 64),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTaxLotVarianceView> toDefaultTaxLotVarianceViews(List<DefaultTaxLotVariance> items) {
        List<DefaultTaxLotVarianceView> views = new ArrayList<>();
        for (DefaultTaxLotVariance item : items) {
            views.add(toDefaultTaxLotVarianceView(item));
        }
        return views;
    }

    public static double sumDefaultTaxLotVarianceView(DefaultTaxLotVarianceView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedBookingDate + parsedApprovalLimit + (double) parsedWindowDays;
    }
}
