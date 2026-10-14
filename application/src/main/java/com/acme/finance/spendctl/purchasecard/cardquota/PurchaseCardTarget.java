package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.text.Text;

/** A purchase card target. Its code is unique within a tenant. */
public final class PurchaseCardTarget {
    private String code;
    private final String title;
    private String region;
    private String ownerId;
    private final double threshold;
    private final double cost;
    private final int bookingDate;
    private int startsAt;
    private PurchaseCardTargetStatus status;

    public PurchaseCardTarget(
            String code,
            String title,
            String region,
            String ownerId,
            double threshold,
            double cost,
            int bookingDate,
            int startsAt,
            PurchaseCardTargetStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.ownerId = ownerId;
        this.threshold = threshold;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.startsAt = startsAt;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public PurchaseCardTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PurchaseCardTargetStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PurchaseCardTargetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) startsAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public PurchaseCardTarget copy() {
        return new PurchaseCardTarget(code, title, region, ownerId, threshold, cost, bookingDate, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
