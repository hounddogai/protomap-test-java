package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendReservationViews {
    private VendorSpendReservationViews() {}

    public static VendorSpendReservationView toVendorSpendReservationView(VendorSpendReservation item) {
        return new VendorSpendReservationView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendReservationView> toVendorSpendReservationViews(List<VendorSpendReservation> items) {
        List<VendorSpendReservationView> views = new ArrayList<>();
        for (VendorSpendReservation item : items) {
            views.add(toVendorSpendReservationView(item));
        }
        return views;
    }

    public static double sumVendorSpendReservationView(VendorSpendReservationView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedSequence + (double) parsedValueDate;
    }
}
