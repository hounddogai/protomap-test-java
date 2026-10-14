package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a pending rating request and its current status. */
public final class PendingRatingRequest {
    private String code;
    private final String name;
    private String region;
    private final int windowDays;
    private final String counterparty;
    private int startsAt;
    private final String reviewer;
    private final double taxRate;
    private PendingRatingRequestStatus status;

    public PendingRatingRequest(
            String code,
            String name,
            String region,
            int windowDays,
            String counterparty,
            int startsAt,
            String reviewer,
            double taxRate,
            PendingRatingRequestStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.windowDays = windowDays;
        this.counterparty = counterparty;
        this.startsAt = startsAt;
        this.reviewer = reviewer;
        this.taxRate = taxRate;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PendingRatingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRatingRequestStatus status) {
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

    public boolean canMoveTo(PendingRatingRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingRatingRequestStatus.APPROVED;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingRatingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending rating request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) windowDays * taxRate * 100.0) / 100.0;
    }

    public PendingRatingRequest copy() {
        return new PendingRatingRequest(
                code,
                name,
                region,
                windowDays,
                counterparty,
                startsAt,
                reviewer,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
