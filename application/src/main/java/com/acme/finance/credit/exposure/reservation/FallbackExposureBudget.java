package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a fallback exposure budget and its current status. */
public final class FallbackExposureBudget {
    private String code;
    private String name;
    private String label;
    private final String description;
    private int startsAt;
    private final int endsAt;
    private final boolean visible;
    private final String segment;
    private final int batchSize;
    private final double amount;
    private final String region;
    private FallbackExposureBudgetStatus status;

    public FallbackExposureBudget(
            String code,
            String name,
            String label,
            String description,
            int startsAt,
            int endsAt,
            boolean visible,
            String segment,
            int batchSize,
            double amount,
            String region,
            FallbackExposureBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.description = description;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.visible = visible;
        this.segment = segment;
        this.batchSize = batchSize;
        this.amount = amount;
        this.region = region;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public FallbackExposureBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackExposureBudgetStatus status) {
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

    public boolean canMoveTo(FallbackExposureBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FallbackExposureBudgetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == FallbackExposureBudgetStatus.PUBLISHED || next == FallbackExposureBudgetStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == FallbackExposureBudgetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackExposureBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback exposure budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) endsAt - (double) startsAt) * 100.0) / 100.0;
    }

    public FallbackExposureBudget copy() {
        return new FallbackExposureBudget(
                code,
                name,
                label,
                description,
                startsAt,
                endsAt,
                visible,
                segment,
                batchSize,
                amount,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
