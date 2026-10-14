package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAmortizationReservationViews {
    private CappedAmortizationReservationViews() {}

    public static CappedAmortizationReservationView toCappedAmortizationReservationView(CappedAmortizationReservation item) {
        return new CappedAmortizationReservationView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCapacity()),
                item.getPhone(),
                Text.truncate(item.getNotes(), 40),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getUpdatedAt()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAmortizationReservationView> toCappedAmortizationReservationViews(List<CappedAmortizationReservation> items) {
        List<CappedAmortizationReservationView> views = new ArrayList<>();
        for (CappedAmortizationReservation item : items) {
            views.add(toCappedAmortizationReservationView(item));
        }
        return views;
    }

    public static double sumCappedAmortizationReservationView(CappedAmortizationReservationView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedValueDate + parsedAmount + parsedFloorValue;
    }
}
