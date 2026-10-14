package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;

/** The record of a pending cash position request and its current status. */
public final class PendingCashPositionRequest {
    private final String code;
    private String name;
    private double margin;
    private final String source;
    private String ownerId;
    private int startsAt;
    private final String country;
    private final int tenorDays;
    private double principal;
    private final double discount;
    private PendingCashPositionRequestStatus status;

    public PendingCashPositionRequest(
            String code,
            String name,
            double margin,
            String source,
            String ownerId,
            int startsAt,
            String country,
            int tenorDays,
            double principal,
            double discount,
            PendingCashPositionRequestStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.source = source;
        this.ownerId = ownerId;
        this.startsAt = startsAt;
        this.country = country;
        this.tenorDays = tenorDays;
        this.principal = principal;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSource() {
        return source;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getDiscount() {
        return discount;
    }

    public PendingCashPositionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCashPositionRequestStatus status) {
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

    public boolean canMoveTo(PendingCashPositionRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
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
                return next == PendingCashPositionRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingCashPositionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending cash position request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending cash position request", code);
    }

    public double netVolume() {
        return Math.round((margin - (double) tenorDays) * 100.0) / 100.0;
    }

    public PendingCashPositionRequest copy() {
        return new PendingCashPositionRequest(
                code,
                name,
                margin,
                source,
                ownerId,
                startsAt,
                country,
                tenorDays,
                principal,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
