package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementAllocationViews {
    private BankStatementAllocationViews() {}

    public static BankStatementAllocationView toBankStatementAllocationView(BankStatementAllocation item) {
        return new BankStatementAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getCapacity()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getReviewer(), 80),
                Text.truncate(item.getOwnerId(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementAllocationView> toBankStatementAllocationViews(List<BankStatementAllocation> items) {
        List<BankStatementAllocationView> views = new ArrayList<>();
        for (BankStatementAllocation item : items) {
            views.add(toBankStatementAllocationView(item));
        }
        return views;
    }

    public static double sumBankStatementAllocationView(BankStatementAllocationView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedCapacity + parsedFxRate;
    }
}
