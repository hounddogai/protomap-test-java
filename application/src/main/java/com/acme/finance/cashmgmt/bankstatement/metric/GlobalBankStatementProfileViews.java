package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalBankStatementProfileViews {
    private GlobalBankStatementProfileViews() {}

    public static GlobalBankStatementProfileView toGlobalBankStatementProfileView(GlobalBankStatementProfile item) {
        return new GlobalBankStatementProfileView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getStartsAt()),
                item.getLedgerCode(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalBankStatementProfileView> toGlobalBankStatementProfileViews(List<GlobalBankStatementProfile> items) {
        List<GlobalBankStatementProfileView> views = new ArrayList<>();
        for (GlobalBankStatementProfile item : items) {
            views.add(toGlobalBankStatementProfileView(item));
        }
        return views;
    }

    public static double sumGlobalBankStatementProfileView(GlobalBankStatementProfileView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedStartsAt + (double) parsedExpiresAt;
    }
}
