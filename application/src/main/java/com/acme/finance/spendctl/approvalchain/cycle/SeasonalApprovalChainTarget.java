package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal approval chain target and its current status. */
public final class SeasonalApprovalChainTarget {
    private final String code;
    private final String name;
    private int endsAt;
    private final String phone;
    private final double approvalLimit;
    private final String invoiceRef;
    private final String timezone;
    private SeasonalApprovalChainTargetStatus status;

    public SeasonalApprovalChainTarget(
            String code,
            String name,
            int endsAt,
            String phone,
            double approvalLimit,
            String invoiceRef,
            String timezone,
            SeasonalApprovalChainTargetStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.invoiceRef = invoiceRef;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public SeasonalApprovalChainTargetStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalApprovalChainTargetStatus status) {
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

    public boolean canMoveTo(SeasonalApprovalChainTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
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
                return next == SeasonalApprovalChainTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalApprovalChainTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal approval chain target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal approval chain target", code);
    }

    public double effectiveValue() {
        return Math.round((approvalLimit + (double) endsAt) * 100.0) / 100.0;
    }

    public SeasonalApprovalChainTarget copy() {
        return new SeasonalApprovalChainTarget(code, name, endsAt, phone, approvalLimit, invoiceRef, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
