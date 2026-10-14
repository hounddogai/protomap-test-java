package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictWithholdingProfileViews {
    private StrictWithholdingProfileViews() {}

    public static StrictWithholdingProfileView toStrictWithholdingProfileView(StrictWithholdingProfile item) {
        return new StrictWithholdingProfileView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getUpdatedAt()),
                item.getPhone(),
                Text.truncate(item.getInvoiceRef(), 120),
                Text.truncate(item.getChannel(), 40),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictWithholdingProfileView> toStrictWithholdingProfileViews(List<StrictWithholdingProfile> items) {
        List<StrictWithholdingProfileView> views = new ArrayList<>();
        for (StrictWithholdingProfile item : items) {
            views.add(toStrictWithholdingProfileView(item));
        }
        return views;
    }

    public static double sumStrictWithholdingProfileView(StrictWithholdingProfileView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedFloorValue + (double) parsedTenorDays + (double) parsedUpdatedAt;
    }
}
