package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;

/** A fund claim as the fund team keeps it. */
public final class FundClaim {
    private String code;
    private String title;
    private double amount;
    private final String segment;
    private final int attempts;
    private String invoiceRef;
    private final String glAccount;
    private FundClaimStatus status;

    public FundClaim(
            String code,
            String title,
            double amount,
            String segment,
            int attempts,
            String invoiceRef,
            String glAccount,
            FundClaimStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.segment = segment;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public FundClaimStatus getStatus() {
        return status;
    }

    public void setStatus(FundClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FundClaimStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((amount + (double) attempts) * 100.0) / 100.0;
    }

    public FundClaim copy() {
        return new FundClaim(code, title, amount, segment, attempts, invoiceRef, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
