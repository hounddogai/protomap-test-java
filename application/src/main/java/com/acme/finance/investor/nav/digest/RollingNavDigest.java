package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;

/** One rolling nav digest, with what the planners need to act on it. */
public final class RollingNavDigest {
    private final String code;
    private String label;
    private String entityCode;
    private final String title;
    private final int limit;
    private double cost;
    private RollingNavDigestStatus status;

    public RollingNavDigest(
            String code,
            String label,
            String entityCode,
            String title,
            int limit,
            double cost,
            RollingNavDigestStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.title = title;
        this.limit = limit;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public RollingNavDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNavDigestStatus status) {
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

    public boolean canMoveTo(RollingNavDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingNavDigestStatus.REVOKED || next == RollingNavDigestStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RollingNavDigestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RollingNavDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingNavDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nav digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) limit + cost) * 100.0) / 100.0;
    }

    public RollingNavDigest copy() {
        return new RollingNavDigest(code, label, entityCode, title, limit, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
