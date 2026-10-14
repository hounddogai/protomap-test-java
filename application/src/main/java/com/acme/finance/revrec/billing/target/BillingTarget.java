package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.text.Text;

/** One billing target, with what the planners need to act on it. */
public final class BillingTarget {
    private final String code;
    private final String label;
    private int startsAt;
    private final String entityCode;
    private final String segment;
    private final double rate;
    private final String externalRef;
    private final boolean pinned;
    private final double fxRate;
    private BillingTargetStatus status;

    public BillingTarget(
            String code,
            String label,
            int startsAt,
            String entityCode,
            String segment,
            double rate,
            String externalRef,
            boolean pinned,
            double fxRate,
            BillingTargetStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.segment = segment;
        this.rate = rate;
        this.externalRef = externalRef;
        this.pinned = pinned;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public double getRate() {
        return rate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getFxRate() {
        return fxRate;
    }

    public BillingTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BillingTargetStatus status) {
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

    public boolean canMoveTo(BillingTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BillingTargetStatus.VALIDATED || next == BillingTargetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BillingTargetStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round((fxRate - rate) * 100.0) / 100.0;
    }

    public BillingTarget copy() {
        return new BillingTarget(code, label, startsAt, entityCode, segment, rate, externalRef, pinned, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
