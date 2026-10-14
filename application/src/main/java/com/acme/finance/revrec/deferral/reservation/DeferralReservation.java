package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a deferral reservation and its current status. */
public final class DeferralReservation {
    private final String code;
    private final String title;
    private int endsAt;
    private String checksum;
    private String ownerId;
    private double amount;
    private double approvalLimit;
    private final double floorValue;
    private final int startsAt;
    private final String counterparty;
    private final int durationMinutes;
    private DeferralReservationStatus status;

    public DeferralReservation(
            String code,
            String title,
            int endsAt,
            String checksum,
            String ownerId,
            double amount,
            double approvalLimit,
            double floorValue,
            int startsAt,
            String counterparty,
            int durationMinutes,
            DeferralReservationStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.checksum = checksum;
        this.ownerId = ownerId;
        this.amount = amount;
        this.approvalLimit = approvalLimit;
        this.floorValue = floorValue;
        this.startsAt = startsAt;
        this.counterparty = counterparty;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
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

    public int getStartsAt() {
        return startsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public DeferralReservationStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralReservationStatus status) {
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

    public boolean canMoveTo(DeferralReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DeferralReservationStatus.APPROVED || next == DeferralReservationStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DeferralReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DeferralReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "deferral reservation", code);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes + approvalLimit) * 100.0) / 100.0;
    }

    public DeferralReservation copy() {
        return new DeferralReservation(
                code,
                title,
                endsAt,
                checksum,
                ownerId,
                amount,
                approvalLimit,
                floorValue,
                startsAt,
                counterparty,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
