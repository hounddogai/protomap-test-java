package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;

/** The record of a weighted filing plan and its current status. */
public final class WeightedFilingPlan {
    private final String code;
    private final String title;
    private final String entityCode;
    private final int attempts;
    private final String description;
    private final double minimum;
    private final double margin;
    private final boolean archived;
    private final String category;
    private final String ledgerCode;
    private WeightedFilingPlanStatus status;

    public WeightedFilingPlan(
            String code,
            String title,
            String entityCode,
            int attempts,
            String description,
            double minimum,
            double margin,
            boolean archived,
            String category,
            String ledgerCode,
            WeightedFilingPlanStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.attempts = attempts;
        this.description = description;
        this.minimum = minimum;
        this.margin = margin;
        this.archived = archived;
        this.category = category;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getDescription() {
        return description;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCategory() {
        return category;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public WeightedFilingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFilingPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedFilingPlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedFilingPlanStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedFilingPlanStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedFilingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted filing plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(minimum * margin * 100.0) / 100.0;
    }

    public WeightedFilingPlan copy() {
        return new WeightedFilingPlan(
                code,
                title,
                entityCode,
                attempts,
                description,
                minimum,
                margin,
                archived,
                category,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
