package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a capped deferral record and its current status. */
public final class CappedDeferralRecord {
    private String code;
    private final String title;
    private double approvalLimit;
    private final double interestRate;
    private final String timezone;
    private String invoiceRef;
    private double ceiling;
    private final int attempts;
    private CappedDeferralRecordStatus status;

    public CappedDeferralRecord(
            String code,
            String title,
            double approvalLimit,
            double interestRate,
            String timezone,
            String invoiceRef,
            double ceiling,
            int attempts,
            CappedDeferralRecordStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.interestRate = interestRate;
        this.timezone = timezone;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.attempts = attempts;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getAttempts() {
        return attempts;
    }

    public CappedDeferralRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDeferralRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedDeferralRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CappedDeferralRecordStatus.READY || next == CappedDeferralRecordStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == CappedDeferralRecordStatus.DRAINING || next == CappedDeferralRecordStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedDeferralRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped deferral record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round((interestRate + (double) attempts) * 100.0) / 100.0;
    }

    public CappedDeferralRecord copy() {
        return new CappedDeferralRecord(
                code,
                title,
                approvalLimit,
                interestRate,
                timezone,
                invoiceRef,
                ceiling,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
