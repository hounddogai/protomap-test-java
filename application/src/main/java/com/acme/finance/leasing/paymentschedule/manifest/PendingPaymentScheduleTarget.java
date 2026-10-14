package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;

/** One pending payment schedule target, with what the planners need to act on it. */
public final class PendingPaymentScheduleTarget {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String label;
    private final String country;
    private final double threshold;
    private final String costCenter;
    private final int sequence;
    private PendingPaymentScheduleTargetStatus status;

    public PendingPaymentScheduleTarget(
            String code,
            String name,
            double taxRate,
            String label,
            String country,
            double threshold,
            String costCenter,
            int sequence,
            PendingPaymentScheduleTargetStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.label = label;
        this.country = country;
        this.threshold = threshold;
        this.costCenter = costCenter;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public PendingPaymentScheduleTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPaymentScheduleTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingPaymentScheduleTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingPaymentScheduleTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending payment schedule target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) sequence - threshold) * 100.0) / 100.0;
    }

    public PendingPaymentScheduleTarget copy() {
        return new PendingPaymentScheduleTarget(
                code,
                name,
                taxRate,
                label,
                country,
                threshold,
                costCenter,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
