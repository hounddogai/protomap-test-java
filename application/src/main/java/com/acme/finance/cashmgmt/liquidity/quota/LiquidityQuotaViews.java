package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityQuotaViews {
    private LiquidityQuotaViews() {}

    public static LiquidityQuotaView toLiquidityQuotaView(LiquidityQuota item) {
        return new LiquidityQuotaView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLedgerCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isActive()),
                item.getCountry(),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityQuotaView> toLiquidityQuotaViews(List<LiquidityQuota> items) {
        List<LiquidityQuotaView> views = new ArrayList<>();
        for (LiquidityQuota item : items) {
            views.add(toLiquidityQuotaView(item));
        }
        return views;
    }

    public static double sumLiquidityQuotaView(LiquidityQuotaView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return parsedAmount + parsedApprovalLimit + (double) parsedCreatedAt;
    }
}
