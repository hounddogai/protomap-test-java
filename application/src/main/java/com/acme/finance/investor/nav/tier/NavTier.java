package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;

/** A nav tier as the nav team keeps it. */
public final class NavTier {
    private final String code;
    private final String label;
    private final double rate;
    private final String segment;
    private String entityCode;
    private final String source;
    private int endsAt;
    private int updatedAt;
    private final boolean approved;
    private int capacity;
    private NavTierStatus status;

    public NavTier(
            String code,
            String label,
            double rate,
            String segment,
            String entityCode,
            String source,
            int endsAt,
            int updatedAt,
            boolean approved,
            int capacity,
            NavTierStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.segment = segment;
        this.entityCode = entityCode;
        this.source = source;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.approved = approved;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getSource() {
        return source;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public NavTierStatus getStatus() {
        return status;
    }

    public void setStatus(NavTierStatus status) {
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

    public boolean canMoveTo(NavTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == NavTierStatus.RUNNING || next == NavTierStatus.DONE;
            }
            case RUNNING -> {
                return next == NavTierStatus.FAILED;
            }
            case DONE -> {
                return next == NavTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(NavTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round((rate + (double) updatedAt) * 100.0) / 100.0;
    }

    public NavTier copy() {
        return new NavTier(
                code,
                label,
                rate,
                segment,
                entityCode,
                source,
                endsAt,
                updatedAt,
                approved,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
