package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled scenario template and its current status. */
public final class ScheduledScenarioTemplate {
    private final String code;
    private final String name;
    private final double score;
    private final double ratio;
    private final int windowDays;
    private final String category;
    private final boolean approved;
    private final int graceDays;
    private final int limit;
    private final String costCenter;
    private final double discount;
    private ScheduledScenarioTemplateStatus status;

    public ScheduledScenarioTemplate(
            String code,
            String name,
            double score,
            double ratio,
            int windowDays,
            String category,
            boolean approved,
            int graceDays,
            int limit,
            String costCenter,
            double discount,
            ScheduledScenarioTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.category = category;
        this.approved = approved;
        this.graceDays = graceDays;
        this.limit = limit;
        this.costCenter = costCenter;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCategory() {
        return category;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getDiscount() {
        return discount;
    }

    public ScheduledScenarioTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledScenarioTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledScenarioTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduledScenarioTemplateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledScenarioTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled scenario template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled scenario template", code);
    }

    public double adjustedTotal() {
        return Math.round((double) windowDays * ratio * 100.0) / 100.0;
    }

    public ScheduledScenarioTemplate copy() {
        return new ScheduledScenarioTemplate(
                code,
                name,
                score,
                ratio,
                windowDays,
                category,
                approved,
                graceDays,
                limit,
                costCenter,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
