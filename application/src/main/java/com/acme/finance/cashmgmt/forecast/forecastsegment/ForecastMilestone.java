package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;

/** One forecast milestone, with what the planners need to act on it. */
public final class ForecastMilestone {
    private final String code;
    private final String title;
    private String costCenter;
    private double weight;
    private double principal;
    private final double budget;
    private String reviewer;
    private ForecastMilestoneStatus status;

    public ForecastMilestone(
            String code,
            String title,
            String costCenter,
            double weight,
            double principal,
            double budget,
            String reviewer,
            ForecastMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.weight = weight;
        this.principal = principal;
        this.budget = budget;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public ForecastMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastMilestoneStatus status) {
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

    public boolean canMoveTo(ForecastMilestoneStatus next) {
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
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ForecastMilestoneStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ForecastMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round(principal * budget * 100.0) / 100.0;
    }

    public ForecastMilestone copy() {
        return new ForecastMilestone(code, title, costCenter, weight, principal, budget, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
