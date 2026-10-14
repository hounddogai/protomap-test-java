package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotScheduleViews {
    private TaxLotScheduleViews() {}

    public static TaxLotScheduleView toTaxLotScheduleView(TaxLotSchedule item) {
        return new TaxLotScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCountry(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getLocale(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotScheduleView> toTaxLotScheduleViews(List<TaxLotSchedule> items) {
        List<TaxLotScheduleView> views = new ArrayList<>();
        for (TaxLotSchedule item : items) {
            views.add(toTaxLotScheduleView(item));
        }
        return views;
    }

    public static double sumTaxLotScheduleView(TaxLotScheduleView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedRate + (double) parsedLimit + parsedDiscount;
    }
}
