package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCollateralSegmentViews {
    private ManualCollateralSegmentViews() {}

    public static ManualCollateralSegmentView toManualCollateralSegmentView(ManualCollateralSegment item) {
        return new ManualCollateralSegmentView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getGraceDays()),
                item.getInvoiceRef(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getCostCenter(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCollateralSegmentView> toManualCollateralSegmentViews(List<ManualCollateralSegment> items) {
        List<ManualCollateralSegmentView> views = new ArrayList<>();
        for (ManualCollateralSegment item : items) {
            views.add(toManualCollateralSegmentView(item));
        }
        return views;
    }

    public static double sumManualCollateralSegmentView(ManualCollateralSegmentView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedLimit + (double) parsedGraceDays + (double) parsedCapacity;
    }
}
