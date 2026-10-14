package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.text.Text;

/** The record of a collateral summary and its current status. */
public final class CollateralSummary {
    private final String code;
    private final String title;
    private final String name;
    private final String segment;
    private final double floorValue;
    private final double weight;
    private final double exposure;
    private final String description;
    private CollateralSummaryStatus status;

    public CollateralSummary(
            String code,
            String title,
            String name,
            String segment,
            double floorValue,
            double weight,
            double exposure,
            String description,
            CollateralSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.segment = segment;
        this.floorValue = floorValue;
        this.weight = weight;
        this.exposure = exposure;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getWeight() {
        return weight;
    }

    public double getExposure() {
        return exposure;
    }

    public String getDescription() {
        return description;
    }

    public CollateralSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CollateralSummaryStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(exposure * weight * 100.0) / 100.0;
    }

    public CollateralSummary copy() {
        return new CollateralSummary(code, title, name, segment, floorValue, weight, exposure, description, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
