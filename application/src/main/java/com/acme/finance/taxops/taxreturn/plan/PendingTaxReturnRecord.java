package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;

/** The record of a pending tax return record and its current status. */
public final class PendingTaxReturnRecord {
    private String code;
    private String title;
    private String phone;
    private final int attempts;
    private final double approvalLimit;
    private PendingTaxReturnRecordStatus status;

    public PendingTaxReturnRecord(
            String code,
            String title,
            String phone,
            int attempts,
            double approvalLimit,
            PendingTaxReturnRecordStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.attempts = attempts;
        this.approvalLimit = approvalLimit;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PendingTaxReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxReturnRecordStatus status) {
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

    public boolean canMoveTo(PendingTaxReturnRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingTaxReturnRecordStatus.WARMING || next == PendingTaxReturnRecordStatus.STOPPED;
            }
            case WARMING -> {
                return next == PendingTaxReturnRecordStatus.DRAINING || next == PendingTaxReturnRecordStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PendingTaxReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((approvalLimit + (double) attempts) * 100.0) / 100.0;
    }

    public PendingTaxReturnRecord copy() {
        return new PendingTaxReturnRecord(code, title, phone, attempts, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
