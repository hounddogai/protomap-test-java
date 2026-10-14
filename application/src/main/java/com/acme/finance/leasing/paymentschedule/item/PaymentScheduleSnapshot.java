package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule snapshot and its current status. */
public final class PaymentScheduleSnapshot {
    private final String code;
    private final String label;
    private int limit;
    private double exposure;
    private String unit;
    private final boolean approved;
    private final double rate;
    private String contactEmail;
    private PaymentScheduleSnapshotStatus status;

    public PaymentScheduleSnapshot(
            String code,
            String label,
            int limit,
            double exposure,
            String unit,
            boolean approved,
            double rate,
            String contactEmail,
            PaymentScheduleSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.exposure = exposure;
        this.unit = unit;
        this.approved = approved;
        this.rate = rate;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRate() {
        return rate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public PaymentScheduleSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleSnapshotStatus status) {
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

    public boolean canMoveTo(PaymentScheduleSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PaymentScheduleSnapshotStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PaymentScheduleSnapshotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PaymentScheduleSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "payment schedule snapshot", code);
    }

    public double netVolume() {
        return Math.round(((double) limit - exposure) * 100.0) / 100.0;
    }

    public PaymentScheduleSnapshot copy() {
        return new PaymentScheduleSnapshot(code, label, limit, exposure, unit, approved, rate, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
