package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineRecordViews {
    private CreditLineRecordViews() {}

    public static CreditLineRecordView toCreditLineRecordView(CreditLineRecord item) {
        return new CreditLineRecordView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getGlAccount(),
                Text.truncate(item.getCountry(), 40),
                Integer.toString(item.getBookingDate()),
                item.getCategory(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getChannel(), 80),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineRecordView> toCreditLineRecordViews(List<CreditLineRecord> items) {
        List<CreditLineRecordView> views = new ArrayList<>();
        for (CreditLineRecord item : items) {
            views.add(toCreditLineRecordView(item));
        }
        return views;
    }

    public static double sumCreditLineRecordView(CreditLineRecordView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedDiscount + parsedFxRate + (double) parsedBookingDate;
    }
}
