package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedStatutoryReturnVarianceViews {
    private CappedStatutoryReturnVarianceViews() {}

    public static CappedStatutoryReturnVarianceView toCappedStatutoryReturnVarianceView(CappedStatutoryReturnVariance item) {
        return new CappedStatutoryReturnVarianceView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getExternalRef(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedStatutoryReturnVarianceView> toCappedStatutoryReturnVarianceViews(List<CappedStatutoryReturnVariance> items) {
        List<CappedStatutoryReturnVarianceView> views = new ArrayList<>();
        for (CappedStatutoryReturnVariance item : items) {
            views.add(toCappedStatutoryReturnVarianceView(item));
        }
        return views;
    }

    public static double sumCappedStatutoryReturnVarianceView(CappedStatutoryReturnVarianceView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedBookingDate + parsedTaxRate;
    }
}
