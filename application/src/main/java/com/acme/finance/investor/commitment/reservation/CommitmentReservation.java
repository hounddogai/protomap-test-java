package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.text.Text;

/** One commitment reservation, with what the planners need to act on it. */
public final class CommitmentReservation {
    private String code;
    private String title;
    private final double maximum;
    private final int limit;
    private double discount;
    private int revision;
    private final boolean active;
    private CommitmentReservationStatus status;

    public CommitmentReservation(
            String code,
            String title,
            double maximum,
            int limit,
            double discount,
            int revision,
            boolean active,
            CommitmentReservationStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.limit = limit;
        this.discount = discount;
        this.revision = revision;
        this.active = active;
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

    public double getMaximum() {
        return maximum;
    }

    public int getLimit() {
        return limit;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isActive() {
        return active;
    }

    public CommitmentReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentReservationStatus status) {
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

    public boolean canMoveTo(CommitmentReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CommitmentReservationStatus.REVOKED || next == CommitmentReservationStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == CommitmentReservationStatus.REVOKED || next == CommitmentReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CommitmentReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "commitment reservation", code);
    }

    public double netExposure() {
        return Math.round((discount + (double) limit) * 100.0) / 100.0;
    }

    public CommitmentReservation copy() {
        return new CommitmentReservation(code, title, maximum, limit, discount, revision, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
