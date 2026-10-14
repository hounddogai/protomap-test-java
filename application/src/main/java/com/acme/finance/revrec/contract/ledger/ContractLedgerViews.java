package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractLedgerViews {
    private ContractLedgerViews() {}

    public static ContractLedgerView toContractLedgerView(ContractLedger item) {
        return new ContractLedgerView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                item.getGlAccount(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractLedgerView> toContractLedgerViews(List<ContractLedger> items) {
        List<ContractLedgerView> views = new ArrayList<>();
        for (ContractLedger item : items) {
            views.add(toContractLedgerView(item));
        }
        return views;
    }

    public static double sumContractLedgerView(ContractLedgerView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedGraceDays + (double) parsedEndsAt + parsedFxRate;
    }
}
