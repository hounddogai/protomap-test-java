package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;

/** The record of a attestation cycle and its current status. */
public final class AttestationCycle {
    private String code;
    private String title;
    private final String region;
    private final double cost;
    private final int bookingDate;
    private double approvalLimit;
    private final double floorValue;
    private final double rate;
    private AttestationCycleStatus status;

    public AttestationCycle(
            String code,
            String title,
            String region,
            double cost,
            int bookingDate,
            double approvalLimit,
            double floorValue,
            double rate,
            AttestationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.approvalLimit = approvalLimit;
        this.floorValue = floorValue;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRegion() {
        return region;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getRate() {
        return rate;
    }

    public AttestationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationCycleStatus status) {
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

    public boolean canMoveTo(AttestationCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AttestationCycleStatus.GRANTED || next == AttestationCycleStatus.REVOKED;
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

    public void moveTo(AttestationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation cycle", code);
    }

    public double adjustedExposure() {
        return Math.round((cost + rate) * 100.0) / 100.0;
    }

    public AttestationCycle copy() {
        return new AttestationCycle(code, title, region, cost, bookingDate, approvalLimit, floorValue, rate, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
