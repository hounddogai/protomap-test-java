package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.text.Text;

/** One lenient headcount plan bundle, with what the planners need to act on it. */
public final class LenientHeadcountPlanBundle {
    private final String code;
    private final String name;
    private final double fxRate;
    private final double principal;
    private final String segment;
    private final double interestRate;
    private final String ownerId;
    private final int bookingDate;
    private final int priority;
    private LenientHeadcountPlanBundleStatus status;

    public LenientHeadcountPlanBundle(
            String code,
            String name,
            double fxRate,
            double principal,
            String segment,
            double interestRate,
            String ownerId,
            int bookingDate,
            int priority,
            LenientHeadcountPlanBundleStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.principal = principal;
        this.segment = segment;
        this.interestRate = interestRate;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSegment() {
        return segment;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public LenientHeadcountPlanBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientHeadcountPlanBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientHeadcountPlanBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientHeadcountPlanBundleStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientHeadcountPlanBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient headcount plan bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round((principal - (double) priority) * 100.0) / 100.0;
    }

    public LenientHeadcountPlanBundle copy() {
        return new LenientHeadcountPlanBundle(
                code,
                name,
                fxRate,
                principal,
                segment,
                interestRate,
                ownerId,
                bookingDate,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
