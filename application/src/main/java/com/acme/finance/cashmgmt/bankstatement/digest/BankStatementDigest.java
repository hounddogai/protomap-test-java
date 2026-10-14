package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;

/** A bank statement digest as the bank statement team keeps it. */
public final class BankStatementDigest {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final double taxRate;
    private final int graceDays;
    private final String source;
    private final String contactEmail;
    private final String ledgerCode;
    private final double rate;
    private final double weight;
    private BankStatementDigestStatus status;

    public BankStatementDigest(
            String code,
            String label,
            int tenorDays,
            double taxRate,
            int graceDays,
            String source,
            String contactEmail,
            String ledgerCode,
            double rate,
            double weight,
            BankStatementDigestStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.taxRate = taxRate;
        this.graceDays = graceDays;
        this.source = source;
        this.contactEmail = contactEmail;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public double getWeight() {
        return weight;
    }

    public BankStatementDigestStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BankStatementDigestStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BankStatementDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "bank statement digest", code);
    }

    public double weightedExposure() {
        return Math.round(weight * taxRate * 100.0) / 100.0;
    }

    public BankStatementDigest copy() {
        return new BankStatementDigest(
                code,
                label,
                tenorDays,
                taxRate,
                graceDays,
                source,
                contactEmail,
                ledgerCode,
                rate,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
