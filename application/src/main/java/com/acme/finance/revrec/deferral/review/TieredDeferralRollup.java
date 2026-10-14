package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;

/** A tiered deferral rollup. Its code is unique within a tenant. */
public final class TieredDeferralRollup {
    private final String code;
    private final String name;
    private final String entityCode;
    private final int priority;
    private final String externalRef;
    private final double minimum;
    private final double rate;
    private final String title;
    private final String costCenter;
    private TieredDeferralRollupStatus status;

    public TieredDeferralRollup(
            String code,
            String name,
            String entityCode,
            int priority,
            String externalRef,
            double minimum,
            double rate,
            String title,
            String costCenter,
            TieredDeferralRollupStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.priority = priority;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.rate = rate;
        this.title = title;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getPriority() {
        return priority;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getRate() {
        return rate;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public TieredDeferralRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDeferralRollupStatus status) {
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

    public boolean canMoveTo(TieredDeferralRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredDeferralRollupStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == TieredDeferralRollupStatus.PUBLISHED;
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

    public void moveTo(TieredDeferralRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered deferral rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((rate - (double) priority) * 100.0) / 100.0;
    }

    public TieredDeferralRollup copy() {
        return new TieredDeferralRollup(
                code,
                name,
                entityCode,
                priority,
                externalRef,
                minimum,
                rate,
                title,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
