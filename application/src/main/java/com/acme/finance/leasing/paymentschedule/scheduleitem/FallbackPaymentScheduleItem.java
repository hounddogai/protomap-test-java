package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.text.Text;

/** One fallback payment schedule item, with what the planners need to act on it. */
public final class FallbackPaymentScheduleItem {
    private final String code;
    private final String label;
    private final double threshold;
    private final String counterparty;
    private final String country;
    private final String notes;
    private final String costCenter;
    private int endsAt;
    private FallbackPaymentScheduleItemStatus status;

    public FallbackPaymentScheduleItem(
            String code,
            String label,
            double threshold,
            String counterparty,
            String country,
            String notes,
            String costCenter,
            int endsAt,
            FallbackPaymentScheduleItemStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.counterparty = counterparty;
        this.country = country;
        this.notes = notes;
        this.costCenter = costCenter;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCountry() {
        return country;
    }

    public String getNotes() {
        return notes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public FallbackPaymentScheduleItemStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPaymentScheduleItemStatus status) {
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

    public boolean canMoveTo(FallbackPaymentScheduleItemStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(FallbackPaymentScheduleItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback payment schedule item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((double) endsAt * threshold * 100.0) / 100.0;
    }

    public FallbackPaymentScheduleItem copy() {
        return new FallbackPaymentScheduleItem(
                code,
                label,
                threshold,
                counterparty,
                country,
                notes,
                costCenter,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
