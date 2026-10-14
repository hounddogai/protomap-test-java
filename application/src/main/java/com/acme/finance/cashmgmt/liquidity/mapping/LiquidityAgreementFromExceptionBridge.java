package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.cashmgmt.bankstatement.snapshot.BankStatementAllocationPolicies;
import com.acme.finance.cashmgmt.bankstatement.snapshot.BankStatementException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityAgreementFromExceptionBridge {
    private LiquidityAgreementFromExceptionBridge() {}

    public static Map<String, Double> summarizeBankStatementExceptionsForAgreement(List<BankStatementException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityAgreement> deriveLiquidityAgreementsFromException(List<BankStatementException> items) {
        List<LiquidityAgreement> out = new ArrayList<>();
        for (BankStatementException item : items) {
            LiquidityAgreement derived = LiquidityAgreements.newLiquidityAgreement(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveLiquidityAgreement(LiquidityAgreement item) {
        return BankStatementAllocationPolicies.classifyBankStatementAllocation(item.netTotal());
    }
}
