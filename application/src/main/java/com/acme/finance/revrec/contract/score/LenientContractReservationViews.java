package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientContractReservationViews {
    private LenientContractReservationViews() {}

    public static LenientContractReservationView toLenientContractReservationView(LenientContractReservation item) {
        return new LenientContractReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getLocale(), 120),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientContractReservationView> toLenientContractReservationViews(List<LenientContractReservation> items) {
        List<LenientContractReservationView> views = new ArrayList<>();
        for (LenientContractReservation item : items) {
            views.add(toLenientContractReservationView(item));
        }
        return views;
    }

    public static double sumLenientContractReservationView(LenientContractReservationView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedEndsAt + parsedFloorValue + parsedCeiling;
    }
}
