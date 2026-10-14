package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRightOfUseOverrideViews {
    private PrimaryRightOfUseOverrideViews() {}

    public static PrimaryRightOfUseOverrideView toPrimaryRightOfUseOverrideView(PrimaryRightOfUseOverride item) {
        return new PrimaryRightOfUseOverrideView(
                item.getCode(),
                item.getTitle(),
                item.getPhone(),
                Text.truncate(item.getEntityCode(), 80),
                item.getOwnerId(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getLedgerCode(), 120),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getChannel(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRightOfUseOverrideView> toPrimaryRightOfUseOverrideViews(List<PrimaryRightOfUseOverride> items) {
        List<PrimaryRightOfUseOverrideView> views = new ArrayList<>();
        for (PrimaryRightOfUseOverride item : items) {
            views.add(toPrimaryRightOfUseOverrideView(item));
        }
        return views;
    }

    public static double sumPrimaryRightOfUseOverrideView(PrimaryRightOfUseOverrideView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedExpiresAt + (double) parsedTenorDays;
    }
}
