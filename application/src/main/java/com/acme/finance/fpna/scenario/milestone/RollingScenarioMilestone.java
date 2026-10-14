package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a rolling scenario milestone and its current status. */
public final class RollingScenarioMilestone {
    private String code;
    private String label;
    private String locale;
    private double budget;
    private final String category;
    private final String fiscalPeriod;
    private final String name;
    private final String reviewer;
    private double score;
    private final String ownerId;
    private final String title;
    private RollingScenarioMilestoneStatus status;

    public RollingScenarioMilestone(
            String code,
            String label,
            String locale,
            double budget,
            String category,
            String fiscalPeriod,
            String name,
            String reviewer,
            double score,
            String ownerId,
            String title,
            RollingScenarioMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.budget = budget;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.name = name;
        this.reviewer = reviewer;
        this.score = score;
        this.ownerId = ownerId;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTitle() {
        return title;
    }

    public RollingScenarioMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RollingScenarioMilestoneStatus status) {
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

    public boolean canMoveTo(RollingScenarioMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingScenarioMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RollingScenarioMilestoneStatus.REVOKED || next == RollingScenarioMilestoneStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingScenarioMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling scenario milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netValue() {
        return Math.round((budget + score) * 100.0) / 100.0;
    }

    public RollingScenarioMilestone copy() {
        return new RollingScenarioMilestone(
                code,
                label,
                locale,
                budget,
                category,
                fiscalPeriod,
                name,
                reviewer,
                score,
                ownerId,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
