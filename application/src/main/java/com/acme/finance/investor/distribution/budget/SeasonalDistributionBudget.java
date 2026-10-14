package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal distribution budget and its current status. */
public final class SeasonalDistributionBudget {
    private final String code;
    private String title;
    private final boolean archived;
    private double floorValue;
    private final double margin;
    private final String ledgerCode;
    private int startsAt;
    private final String region;
    private SeasonalDistributionBudgetStatus status;

    public SeasonalDistributionBudget(
            String code,
            String title,
            boolean archived,
            double floorValue,
            double margin,
            String ledgerCode,
            int startsAt,
            String region,
            SeasonalDistributionBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.floorValue = floorValue;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.startsAt = startsAt;
        this.region = region;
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

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getRegion() {
        return region;
    }

    public SeasonalDistributionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalDistributionBudgetStatus status) {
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

    public boolean canMoveTo(SeasonalDistributionBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(SeasonalDistributionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal distribution budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round((floorValue + margin) * 100.0) / 100.0;
    }

    public SeasonalDistributionBudget copy() {
        return new SeasonalDistributionBudget(
                code,
                title,
                archived,
                floorValue,
                margin,
                ledgerCode,
                startsAt,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
