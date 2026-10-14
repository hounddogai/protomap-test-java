package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVendorSpendLedgerViews {
    private RegionalVendorSpendLedgerViews() {}

    public static RegionalVendorSpendLedgerView toRegionalVendorSpendLedgerView(RegionalVendorSpendLedger item) {
        return new RegionalVendorSpendLedgerView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVendorSpendLedgerView> toRegionalVendorSpendLedgerViews(List<RegionalVendorSpendLedger> items) {
        List<RegionalVendorSpendLedgerView> views = new ArrayList<>();
        for (RegionalVendorSpendLedger item : items) {
            views.add(toRegionalVendorSpendLedgerView(item));
        }
        return views;
    }

    public static double sumRegionalVendorSpendLedgerView(RegionalVendorSpendLedgerView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedTenorDays + parsedFloorValue + parsedInterestRate;
    }
}
