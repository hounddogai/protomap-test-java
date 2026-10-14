package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.text.Text;

/** The record of a manual vendor spend schedule and its current status. */
public final class ManualVendorSpendSchedule {
    private final String code;
    private String title;
    private final double interestRate;
    private final boolean approved;
    private String segment;
    private String country;
    private final double floorValue;
    private ManualVendorSpendScheduleStatus status;

    public ManualVendorSpendSchedule(
            String code,
            String title,
            double interestRate,
            boolean approved,
            String segment,
            String country,
            double floorValue,
            ManualVendorSpendScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.approved = approved;
        this.segment = segment;
        this.country = country;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ManualVendorSpendScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualVendorSpendScheduleStatus status) {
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

    public boolean canMoveTo(ManualVendorSpendScheduleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ManualVendorSpendScheduleStatus.RUNNING || next == ManualVendorSpendScheduleStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualVendorSpendScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual vendor spend schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round((floorValue + interestRate) * 100.0) / 100.0;
    }

    public ManualVendorSpendSchedule copy() {
        return new ManualVendorSpendSchedule(code, title, interestRate, approved, segment, country, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
