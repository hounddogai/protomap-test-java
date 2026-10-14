package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.text.Text;

/** The record of a lenient driver claim and its current status. */
public final class LenientDriverClaim {
    private final String code;
    private final String title;
    private final boolean active;
    private final int windowDays;
    private final double discount;
    private final double rate;
    private final int limit;
    private LenientDriverClaimStatus status;

    public LenientDriverClaim(
            String code,
            String title,
            boolean active,
            int windowDays,
            double discount,
            double rate,
            int limit,
            LenientDriverClaimStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.windowDays = windowDays;
        this.discount = discount;
        this.rate = rate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public int getLimit() {
        return limit;
    }

    public LenientDriverClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LenientDriverClaimStatus status) {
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

    public boolean canMoveTo(LenientDriverClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientDriverClaimStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LenientDriverClaimStatus.DONE || next == LenientDriverClaimStatus.FAILED;
            }
            case DONE -> {
                return next == LenientDriverClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientDriverClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient driver claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) windowDays * rate * 100.0) / 100.0;
    }

    public LenientDriverClaim copy() {
        return new LenientDriverClaim(code, title, active, windowDays, discount, rate, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
