package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.text.Text;

/** One plan version rollup, with what the planners need to act on it. */
public final class PlanVersionRollup {
    private final String code;
    private String title;
    private String summary;
    private final int valueDate;
    private final double score;
    private final double discount;
    private final String reviewer;
    private final String country;
    private final double cost;
    private PlanVersionRollupStatus status;

    public PlanVersionRollup(
            String code,
            String title,
            String summary,
            int valueDate,
            double score,
            double discount,
            String reviewer,
            String country,
            double cost,
            PlanVersionRollupStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.valueDate = valueDate;
        this.score = score;
        this.discount = discount;
        this.reviewer = reviewer;
        this.country = country;
        this.cost = cost;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCountry() {
        return country;
    }

    public double getCost() {
        return cost;
    }

    public PlanVersionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionRollupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PlanVersionRollupStatus.READY || next == PlanVersionRollupStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PlanVersionRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netValue() {
        return Math.round((discount + score) * 100.0) / 100.0;
    }

    public PlanVersionRollup copy() {
        return new PlanVersionRollup(code, title, summary, valueDate, score, discount, reviewer, country, cost, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
