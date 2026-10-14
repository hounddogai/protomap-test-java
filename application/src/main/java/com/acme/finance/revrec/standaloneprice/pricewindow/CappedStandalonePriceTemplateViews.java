package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedStandalonePriceTemplateViews {
    private CappedStandalonePriceTemplateViews() {}

    public static CappedStandalonePriceTemplateView toCappedStandalonePriceTemplateView(CappedStandalonePriceTemplate item) {
        return new CappedStandalonePriceTemplateView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getExternalRef(),
                Text.truncate(item.getLedgerCode(), 80),
                Integer.toString(item.getStartsAt()),
                item.getEntityCode(),
                Text.truncate(item.getContactEmail(), 64),
                item.getUnit(),
                item.getNotes(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedStandalonePriceTemplateView> toCappedStandalonePriceTemplateViews(List<CappedStandalonePriceTemplate> items) {
        List<CappedStandalonePriceTemplateView> views = new ArrayList<>();
        for (CappedStandalonePriceTemplate item : items) {
            views.add(toCappedStandalonePriceTemplateView(item));
        }
        return views;
    }

    public static double sumCappedStandalonePriceTemplateView(CappedStandalonePriceTemplateView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedMaximum + (double) parsedStartsAt + (double) parsedBookingDate;
    }
}
