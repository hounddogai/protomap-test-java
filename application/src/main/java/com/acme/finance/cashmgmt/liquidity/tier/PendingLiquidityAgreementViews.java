package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingLiquidityAgreementViews {
    private PendingLiquidityAgreementViews() {}

    public static PendingLiquidityAgreementView toPendingLiquidityAgreementView(PendingLiquidityAgreement item) {
        return new PendingLiquidityAgreementView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getChannel(),
                Integer.toString(item.getCapacity()),
                item.getChecksum(),
                item.getPhone(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingLiquidityAgreementView> toPendingLiquidityAgreementViews(List<PendingLiquidityAgreement> items) {
        List<PendingLiquidityAgreementView> views = new ArrayList<>();
        for (PendingLiquidityAgreement item : items) {
            views.add(toPendingLiquidityAgreementView(item));
        }
        return views;
    }

    public static double sumPendingLiquidityAgreementView(PendingLiquidityAgreementView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedExposure + parsedRatio + (double) parsedCapacity;
    }
}
