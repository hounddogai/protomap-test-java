package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.text.Text;

/** One accrual reservation, with what the planners need to act on it. */
public final class AccrualReservation {
    private String code;
    private String name;
    private final double score;
    private final String ownerId;
    private double taxRate;
    private final double floorValue;
    private String currency;
    private double weight;
    private AccrualReservationStatus status;

    public AccrualReservation(
            String code,
            String name,
            double score,
            String ownerId,
            double taxRate,
            double floorValue,
            String currency,
            double weight,
            AccrualReservationStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.ownerId = ownerId;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
        this.currency = currency;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public AccrualReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualReservationStatus status) {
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

    public boolean canMoveTo(AccrualReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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
                return next == AccrualReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual reservation", code);
    }

    public double weightedLoad() {
        return Math.round((score + taxRate) * 100.0) / 100.0;
    }

    public AccrualReservation copy() {
        return new AccrualReservation(code, name, score, ownerId, taxRate, floorValue, currency, weight, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
