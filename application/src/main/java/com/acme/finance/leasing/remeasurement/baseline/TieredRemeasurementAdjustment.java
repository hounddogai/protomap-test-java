package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.text.Text;

/** A tiered remeasurement adjustment. Its code is unique within a tenant. */
public final class TieredRemeasurementAdjustment {
    private final String code;
    private final String name;
    private final int valueDate;
    private final int bookingDate;
    private final String source;
    private final String phone;
    private final double approvalLimit;
    private TieredRemeasurementAdjustmentStatus status;

    public TieredRemeasurementAdjustment(
            String code,
            String name,
            int valueDate,
            int bookingDate,
            String source,
            String phone,
            double approvalLimit,
            TieredRemeasurementAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.bookingDate = bookingDate;
        this.source = source;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public TieredRemeasurementAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredRemeasurementAdjustmentStatus status) {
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

    public boolean canMoveTo(TieredRemeasurementAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredRemeasurementAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered remeasurement adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(approvalLimit * (double) valueDate * 100.0) / 100.0;
    }

    public TieredRemeasurementAdjustment copy() {
        return new TieredRemeasurementAdjustment(
                code,
                name,
                valueDate,
                bookingDate,
                source,
                phone,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
