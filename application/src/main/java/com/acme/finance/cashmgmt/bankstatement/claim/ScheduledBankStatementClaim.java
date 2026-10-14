package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled bank statement claim and its current status. */
public final class ScheduledBankStatementClaim {
    private final String code;
    private final String label;
    private final int windowDays;
    private final double approvalLimit;
    private final String summary;
    private final String externalRef;
    private final boolean visible;
    private final String country;
    private ScheduledBankStatementClaimStatus status;

    public ScheduledBankStatementClaim(
            String code,
            String label,
            int windowDays,
            double approvalLimit,
            String summary,
            String externalRef,
            boolean visible,
            String country,
            ScheduledBankStatementClaimStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.approvalLimit = approvalLimit;
        this.summary = summary;
        this.externalRef = externalRef;
        this.visible = visible;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSummary() {
        return summary;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public ScheduledBankStatementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledBankStatementClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledBankStatementClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduledBankStatementClaimStatus.REJECTED || next == ScheduledBankStatementClaimStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduledBankStatementClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledBankStatementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled bank statement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled bank statement claim", code);
    }

    public double adjustedValue() {
        return Math.round(approvalLimit * (double) windowDays * 100.0) / 100.0;
    }

    public ScheduledBankStatementClaim copy() {
        return new ScheduledBankStatementClaim(
                code,
                label,
                windowDays,
                approvalLimit,
                summary,
                externalRef,
                visible,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
