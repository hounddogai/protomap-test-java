package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.text.Text;

/** One seasonal vendor spend schedule, with what the planners need to act on it. */
public final class SeasonalVendorSpendSchedule {
    private final String code;
    private final String name;
    private final String notes;
    private final String ledgerCode;
    private final double floorValue;
    private final double approvalLimit;
    private SeasonalVendorSpendScheduleStatus status;

    public SeasonalVendorSpendSchedule(
            String code,
            String name,
            String notes,
            String ledgerCode,
            double floorValue,
            double approvalLimit,
            SeasonalVendorSpendScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.ledgerCode = ledgerCode;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public SeasonalVendorSpendScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalVendorSpendScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalVendorSpendScheduleStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalVendorSpendScheduleStatus.DONE;
            }
            case QUEUED -> {
                return next == SeasonalVendorSpendScheduleStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SeasonalVendorSpendScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalVendorSpendScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal vendor spend schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal vendor spend schedule", code);
    }

    public double weightedValue() {
        return Math.round(floorValue * approvalLimit * 100.0) / 100.0;
    }

    public SeasonalVendorSpendSchedule copy() {
        return new SeasonalVendorSpendSchedule(code, name, notes, ledgerCode, floorValue, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
