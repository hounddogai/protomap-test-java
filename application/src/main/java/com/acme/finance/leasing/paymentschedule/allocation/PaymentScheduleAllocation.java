package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.text.Text;

/** A payment schedule allocation as the payment schedule team keeps it. */
public final class PaymentScheduleAllocation {
    private String code;
    private String label;
    private int endsAt;
    private final double ratio;
    private String unit;
    private PaymentScheduleAllocationStatus status;

    public PaymentScheduleAllocation(
            String code,
            String label,
            int endsAt,
            double ratio,
            String unit,
            PaymentScheduleAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public PaymentScheduleAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "payment schedule allocation", code);
    }

    public double projectedValue() {
        return Math.round((ratio + (double) endsAt) * 100.0) / 100.0;
    }

    public PaymentScheduleAllocation copy() {
        return new PaymentScheduleAllocation(code, label, endsAt, ratio, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
