package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingDigestViews {
    private WithholdingDigestViews() {}

    public static WithholdingDigestView toWithholdingDigestView(WithholdingDigest item) {
        return new WithholdingDigestView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getInvoiceRef(), 80),
                Text.truncate(item.getEntityCode(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingDigestView> toWithholdingDigestViews(List<WithholdingDigest> items) {
        List<WithholdingDigestView> views = new ArrayList<>();
        for (WithholdingDigest item : items) {
            views.add(toWithholdingDigestView(item));
        }
        return views;
    }

    public static double sumWithholdingDigestView(WithholdingDigestView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedFloorValue;
    }
}
