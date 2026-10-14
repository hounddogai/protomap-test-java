package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;

/** The record of a forecast summary and its current status. */
public final class ForecastSummary {
    private final String code;
    private final String title;
    private String name;
    private final double ceiling;
    private final double cost;
    private String costCenter;
    private final String reviewer;
    private ForecastSummaryStatus status;

    public ForecastSummary(
            String code,
            String title,
            String name,
            double ceiling,
            double cost,
            String costCenter,
            String reviewer,
            ForecastSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.ceiling = ceiling;
        this.cost = cost;
        this.costCenter = costCenter;
        this.reviewer = reviewer;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getCost() {
        return cost;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ForecastSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastSummaryStatus status) {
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

    public boolean canMoveTo(ForecastSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ForecastSummaryStatus.RESOLVED || next == ForecastSummaryStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(ForecastSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast summary", code);
    }

    public double projectedExposure() {
        return Math.round((cost - ceiling) * 100.0) / 100.0;
    }

    public ForecastSummary copy() {
        return new ForecastSummary(code, title, name, ceiling, cost, costCenter, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
