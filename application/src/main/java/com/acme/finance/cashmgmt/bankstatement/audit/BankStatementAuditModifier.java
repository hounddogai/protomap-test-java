package com.acme.finance.cashmgmt.bankstatement.audit;

/** One step of the bank statement audit calculation. */
public interface BankStatementAuditModifier {
    String describe();

    double adjust(BankStatementAudit item, double value);
}
