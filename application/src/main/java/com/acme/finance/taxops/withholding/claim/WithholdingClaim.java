package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.text.Text;

/** A withholding claim. Its code is unique within a tenant. */
public final class WithholdingClaim {
    private String code;
    private String title;
    private String entityCode;
    private String ledgerCode;
    private final double taxRate;
    private final boolean approved;
    private WithholdingClaimStatus status;

    public WithholdingClaim(
            String code,
            String title,
            String entityCode,
            String ledgerCode,
            double taxRate,
            boolean approved,
            WithholdingClaimStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.ledgerCode = ledgerCode;
        this.taxRate = taxRate;
        this.approved = approved;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public WithholdingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingClaimStatus status) {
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

    public boolean canMoveTo(WithholdingClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WithholdingClaimStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WithholdingClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "withholding claim", code);
    }

    public double measuredValue() {
        return taxRate;
    }

    public WithholdingClaim copy() {
        return new WithholdingClaim(code, title, entityCode, ledgerCode, taxRate, approved, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
