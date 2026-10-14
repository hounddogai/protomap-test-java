package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.text.Text;

/** A legacy performance obligation segment as the performance obligation team keeps it. */
public final class LegacyPerformanceObligationSegment {
    private final String code;
    private String title;
    private String ownerId;
    private final double amount;
    private double minimum;
    private final int sequence;
    private String contactEmail;
    private final String fiscalPeriod;
    private int endsAt;
    private final double weight;
    private final String description;
    private LegacyPerformanceObligationSegmentStatus status;

    public LegacyPerformanceObligationSegment(
            String code,
            String title,
            String ownerId,
            double amount,
            double minimum,
            int sequence,
            String contactEmail,
            String fiscalPeriod,
            int endsAt,
            double weight,
            String description,
            LegacyPerformanceObligationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.amount = amount;
        this.minimum = minimum;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.fiscalPeriod = fiscalPeriod;
        this.endsAt = endsAt;
        this.weight = weight;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getSequence() {
        return sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public LegacyPerformanceObligationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPerformanceObligationSegmentStatus status) {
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

    public boolean canMoveTo(LegacyPerformanceObligationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LegacyPerformanceObligationSegmentStatus.APPROVED;
            }
            case APPROVED -> {
                return next == LegacyPerformanceObligationSegmentStatus.REJECTED || next == LegacyPerformanceObligationSegmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LegacyPerformanceObligationSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyPerformanceObligationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy performance obligation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) sequence + amount) * 100.0) / 100.0;
    }

    public LegacyPerformanceObligationSegment copy() {
        return new LegacyPerformanceObligationSegment(
                code,
                title,
                ownerId,
                amount,
                minimum,
                sequence,
                contactEmail,
                fiscalPeriod,
                endsAt,
                weight,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
