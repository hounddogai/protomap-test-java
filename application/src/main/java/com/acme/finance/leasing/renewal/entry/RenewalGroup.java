package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;

/** One renewal group, with what the planners need to act on it. */
public final class RenewalGroup {
    private final String code;
    private final String title;
    private final double floorValue;
    private final double approvalLimit;
    private final String ledgerCode;
    private final int graceDays;
    private RenewalGroupStatus status;

    public RenewalGroup(
            String code,
            String title,
            double floorValue,
            double approvalLimit,
            String ledgerCode,
            int graceDays,
            RenewalGroupStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.ledgerCode = ledgerCode;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public RenewalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalGroupStatus status) {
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

    public boolean canMoveTo(RenewalGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RenewalGroupStatus.VALIDATED || next == RenewalGroupStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RenewalGroupStatus.PUBLISHED || next == RenewalGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RenewalGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RenewalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "renewal group", code);
    }

    public double adjustedValue() {
        return Math.round((floorValue - approvalLimit) * 100.0) / 100.0;
    }

    public RenewalGroup copy() {
        return new RenewalGroup(code, title, floorValue, approvalLimit, ledgerCode, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
