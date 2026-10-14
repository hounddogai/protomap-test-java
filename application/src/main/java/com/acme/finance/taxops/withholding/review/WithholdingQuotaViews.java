package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingQuotaViews {
    private WithholdingQuotaViews() {}

    public static WithholdingQuotaView toWithholdingQuotaView(WithholdingQuota item) {
        return new WithholdingQuotaView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingQuotaView> toWithholdingQuotaViews(List<WithholdingQuota> items) {
        List<WithholdingQuotaView> views = new ArrayList<>();
        for (WithholdingQuota item : items) {
            views.add(toWithholdingQuotaView(item));
        }
        return views;
    }

    public static double sumWithholdingQuotaView(WithholdingQuotaView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedEndsAt;
    }
}
