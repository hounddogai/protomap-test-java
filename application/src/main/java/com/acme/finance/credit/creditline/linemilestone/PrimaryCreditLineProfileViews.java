package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryCreditLineProfileViews {
    private PrimaryCreditLineProfileViews() {}

    public static PrimaryCreditLineProfileView toPrimaryCreditLineProfileView(PrimaryCreditLineProfile item) {
        return new PrimaryCreditLineProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getValueDate()),
                item.getFiscalPeriod(),
                item.getReviewer(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryCreditLineProfileView> toPrimaryCreditLineProfileViews(List<PrimaryCreditLineProfile> items) {
        List<PrimaryCreditLineProfileView> views = new ArrayList<>();
        for (PrimaryCreditLineProfile item : items) {
            views.add(toPrimaryCreditLineProfileView(item));
        }
        return views;
    }

    public static double sumPrimaryCreditLineProfileView(PrimaryCreditLineProfileView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedValueDate + parsedFloorValue;
    }
}
