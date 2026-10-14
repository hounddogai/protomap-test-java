package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;

/** A headcount plan reservation as the headcount plan team keeps it. */
public final class HeadcountPlanReservation {
    private final String code;
    private String label;
    private final String fiscalPeriod;
    private final int limit;
    private String country;
    private HeadcountPlanReservationStatus status;

    public HeadcountPlanReservation(
            String code,
            String label,
            String fiscalPeriod,
            int limit,
            String country,
            HeadcountPlanReservationStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.limit = limit;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getLimit() {
        return limit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public HeadcountPlanReservationStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanReservationStatus status) {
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

    public boolean canMoveTo(HeadcountPlanReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == HeadcountPlanReservationStatus.QUEUED;
            }
            case QUEUED -> {
                return next == HeadcountPlanReservationStatus.DONE;
            }
            case RUNNING -> {
                return next == HeadcountPlanReservationStatus.DONE || next == HeadcountPlanReservationStatus.FAILED;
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

    public void moveTo(HeadcountPlanReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public HeadcountPlanReservation copy() {
        return new HeadcountPlanReservation(code, label, fiscalPeriod, limit, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
