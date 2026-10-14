package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendNoticeViews {
    private VendorSpendNoticeViews() {}

    public static VendorSpendNoticeView toVendorSpendNoticeView(VendorSpendNotice item) {
        return new VendorSpendNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isActive()),
                item.getLedgerCode(),
                item.getCurrency(),
                Integer.toString(item.getWindowDays()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendNoticeView> toVendorSpendNoticeViews(List<VendorSpendNotice> items) {
        List<VendorSpendNoticeView> views = new ArrayList<>();
        for (VendorSpendNotice item : items) {
            views.add(toVendorSpendNoticeView(item));
        }
        return views;
    }

    public static double sumVendorSpendNoticeView(VendorSpendNoticeView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedCreatedAt + (double) parsedWindowDays + parsedFloorValue;
    }
}
