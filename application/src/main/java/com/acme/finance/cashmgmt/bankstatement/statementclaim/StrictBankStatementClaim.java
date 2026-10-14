package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.text.Text;

/** One strict bank statement claim, with what the planners need to act on it. */
public final class StrictBankStatementClaim {
    private String code;
    private String name;
    private int startsAt;
    private int version;
    private String invoiceRef;
    private final int retries;
    private final String description;
    private StrictBankStatementClaimStatus status;

    public StrictBankStatementClaim(
            String code,
            String name,
            int startsAt,
            int version,
            String invoiceRef,
            int retries,
            String description,
            StrictBankStatementClaimStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.version = version;
        this.invoiceRef = invoiceRef;
        this.retries = retries;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public StrictBankStatementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StrictBankStatementClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictBankStatementClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == StrictBankStatementClaimStatus.RESOLVED || next == StrictBankStatementClaimStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == StrictBankStatementClaimStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictBankStatementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict bank statement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "strict bank statement claim", code);
    }

    public double adjustedExposure() {
        return Math.round((double) retries * (double) startsAt * 100.0) / 100.0;
    }

    public StrictBankStatementClaim copy() {
        return new StrictBankStatementClaim(code, name, startsAt, version, invoiceRef, retries, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
